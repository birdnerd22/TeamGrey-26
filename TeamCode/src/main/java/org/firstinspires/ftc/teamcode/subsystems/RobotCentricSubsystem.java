package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;

public class RobotCentricSubsystem extends SubsystemBase {
    private final DcMotor lf, rf, lb, rb;
    private final GoBildaPinpointDriver pinpoint;
    private double heading;
    private double headingOffset = 0;
    private boolean fieldCentric = true;
    private double speedPercent = 100;
    private double turnPercent = 100;

    private boolean headingHold = true;
    private boolean holding = false;
    private double holdHeading = 0;
    private double holdCorrection = 0;
    private final ElapsedTime settleTimer = new ElapsedTime();

    public RobotCentricSubsystem(HardwareMap hardwareMap) {
        lf = hardwareMap.get(DcMotor.class, "lf");
        rf = hardwareMap.get(DcMotor.class, "rf");
        lb = hardwareMap.get(DcMotor.class, "lb");
        rb = hardwareMap.get(DcMotor.class, "rb");

        lf.setDirection(DcMotorSimple.Direction.REVERSE);
        lb.setDirection(DcMotorSimple.Direction.REVERSE);

        for (DcMotor m : new DcMotor[]{lf, lb, rf, rb}) {
            m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
        pinpoint.setOffsets(12, 2, DistanceUnit.CM);
        pinpoint.resetPosAndIMU();
    }

    public void setFieldCentric(boolean fieldCentric) {
        this.fieldCentric = fieldCentric;
    }

    public boolean isFieldCentric() {
        return fieldCentric;
    }

    public void drive(double stickX, double stickY, double stickTurn) {
        double rx = applyDeadzone(Math.pow(stickTurn, 3)) * 0.7 * turnPercent / 100.0;
        double x = scaled(-stickX), y = scaled(stickY);
        double yaw = rawYaw();

        boolean translating = x != 0 || y != 0;
        if (!headingHold || rx != 0 || !translating) {
            settleTimer.reset();
            holding = false;
            holdHeading = yaw;
            holdCorrection = 0;
        } else if (settleTimer.seconds() < 0.2) {
            holding = false;
            holdHeading = yaw;
            holdCorrection = 0;
        } else {
            holding = true;
            double error = Math.atan2(Math.sin(holdHeading - yaw), Math.cos(holdHeading - yaw));
            holdCorrection = Range.clip(1.2 * error,
                    -0.3, 0.3)
                    * 1;//-1 if reversed
            rx = holdCorrection;
        }
        applyPowers(x, y, rx, yaw);
    }

    public void driveWithTurn(double stickX, double stickY, double turnPower) {
        settleTimer.reset();
        holding = false;
        double yaw = rawYaw();
        holdHeading = yaw;
        applyPowers(scaled(-stickX), scaled(stickY), turnPower, yaw);
    }

    public void setHeadingHold(boolean on) {
        headingHold = on;
    }

    public boolean isHeadingHold() {
        return headingHold;
    }

    public boolean isHoldingHeading() {
        return holding;
    }

    public double getHoldCorrection() {
        return holdCorrection;
    }

    private void applyPowers(double x, double y, double rx, double yaw) {
        heading = fieldCentric ? yaw - headingOffset : 0;

        double rotX = x * Math.cos(-heading) - y * Math.sin(-heading);
        double rotY = x * Math.sin(-heading) + y * Math.cos(-heading);

        double denom = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
        lf.setPower((rotY + rotX + rx) / denom);
        rf.setPower((rotY - rotX - rx) / denom);
        lb.setPower((rotY - rotX + rx) / denom);
        rb.setPower((rotY + rotX - rx) / denom);
    }

    public void resetHeading() {
        headingOffset = rawYaw();
    }

    private double rawYaw() {
        pinpoint.update();
        return 1 * pinpoint.getHeading(AngleUnit.RADIANS);
    }

    public double getYawRad() {
        return rawYaw();
    }

    public double getTurnRateDegPerSec() {
        return Math.abs(pinpoint.getHeadingVelocity(UnnormalizedAngleUnit.DEGREES));
    }

    public String getPinpointStatus() {
        return pinpoint.getDeviceStatus().name();
    }

    public double getHeadingDeg() {
        return Math.toDegrees(heading);
    }

    public void stop() {
        lf.setPower(0);
        rf.setPower(0);
        lb.setPower(0);
        rb.setPower(0);
    }

    public void adjustSpeed(double deltaPercent) {
        speedPercent = Math.max(10, Math.min(100, speedPercent + deltaPercent));
    }

    public void adjustTurnSpeed(double deltaPercent) {
        turnPercent = Math.max(10, Math.min(100, turnPercent + deltaPercent));
    }

    public double getSpeedPercent() {
        return speedPercent;
    }

    public double getTurnPercent() {
        return turnPercent;
    }

    private double scaled(double stick) {
        return shape(stick) * speedPercent / 100.0;
    }

    private static double shape(double stick) {
        return applyDeadzone(Math.pow(stick, 3));
    }

    private static double applyDeadzone(double v) {
        return (Math.abs(v) < 0.09) ? 0.0 : v;
    }
}

