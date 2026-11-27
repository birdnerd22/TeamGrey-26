
package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class PIDdriveSubsystem extends SubsystemBase {

    private DcMotor lf, lb, rf, rb;
    private GoBildaPinpointDriver pinpoint;

    // PID constants
    private double kP = 0.8;
    private double kI = 0.0;
    private double kD = 0.04;

    private double integral = 0;
    private double lastError = 0;

    private double targetHeading = 0;
    private boolean headingLocked = false;

    private long lastTime = 0;

    // PID output limit
    private final double MAX_CORRECTION = 0.35;

    public PIDdriveSubsystem(HardwareMap hwMap) {

        lf = hwMap.get(DcMotor.class, "lf");
        lb = hwMap.get(DcMotor.class, "lb");
        rf = hwMap.get(DcMotor.class, "rf");
        rb = hwMap.get(DcMotor.class, "rb");

        rf.setDirection(DcMotorSimple.Direction.REVERSE);
        rb.setDirection(DcMotorSimple.Direction.REVERSE);

        pinpoint = hwMap.get(GoBildaPinpointDriver.class, "pinpoint");

        pinpoint.setOffsets(
                3.122352540023684,
                2.3165247759481113,
                DistanceUnit.INCH
        );

        pinpoint.resetPosAndIMU();
    }

    public void setMotors(double x, double y, double rx) {

        pinpoint.update();

        double heading = pinpoint.getHeading(AngleUnit.RADIANS);

        // Check whether the driver is manually turning
        boolean manualTurn = Math.abs(rx) > 0.05;

        // Check whether the robot is translating
        boolean moving = Math.abs(x) > 0.05 || Math.abs(y) > 0.05;

        double correction = 0;

        if (manualTurn) {

            // Driver has control of rotation
            headingLocked = false;
            integral = 0;
            lastError = 0;

        } else if (moving) {

            // Capture heading when movement starts
            if (!headingLocked) {
                targetHeading = heading;
                headingLocked = true;
                integral = 0;
                lastError = 0;
                lastTime = System.nanoTime();
            }

            // Calculate heading error
            double error = targetHeading - heading;

            // Wrap error between -PI and PI
            error = Math.atan2(Math.sin(error), Math.cos(error));

            // Calculate elapsed time
            long currentTime = System.nanoTime();
            double dt = (currentTime - lastTime) / 1e9;

            if (dt > 0 && dt < 0.1) {

                integral += error * dt;

                // Prevent integral windup
                integral = Math.max(-0.5,
                        Math.min(0.5, integral));

                double derivative = (error - lastError) / dt;

                correction =
                        kP * error +
                                kI * integral +
                                kD * derivative;

                correction = Math.max(-MAX_CORRECTION,
                        Math.min(MAX_CORRECTION, correction));
            }

            lastError = error;
            lastTime = currentTime;

        } else {

            // No movement: reset heading hold
            headingLocked = false;
            integral = 0;
            lastError = 0;
        }

        // Apply cubic joystick scaling
        x = Math.pow(x, 3);
        y = Math.pow(y, 3);
        rx = Math.pow(rx, 3);

        // Add PID correction to rotation
        rx -= correction;

        // Field-centric drive
        double adjustedX =
                x * Math.cos(-heading) - y * Math.sin(-heading);

        double adjustedY =
                x * Math.sin(-heading) + y * Math.cos(-heading);

        // Mecanum wheel calculations
        double lfPower = adjustedX + adjustedY + rx;
        double lbPower = adjustedX - adjustedY + rx;
        double rfPower = adjustedX - adjustedY - rx;
        double rbPower = adjustedX + adjustedY - rx;

        double maxPower = Math.max(1.0,
                Math.max(
                        Math.max(Math.abs(lfPower), Math.abs(lbPower)),
                        Math.max(Math.abs(rfPower), Math.abs(rbPower))
                ));

        lf.setPower(lfPower / maxPower);
        lb.setPower(lbPower / maxPower);
        rf.setPower(rfPower / maxPower);
        rb.setPower(rbPower / maxPower);
    }

    public void brake() {
        lf.setPower(0);
        lb.setPower(0);
        rf.setPower(0);
        rb.setPower(0);
    }

    public void resetIMU() {
        pinpoint.resetPosAndIMU();
        headingLocked = false;
        integral = 0;
        lastError = 0;
    }

    public double getPosX() {
        return pinpoint.getPosX(DistanceUnit.CM);
    }

    public double getPosY() {
        return pinpoint.getPosY(DistanceUnit.CM);
    }

    public double getHeading() {
        return pinpoint.getHeading(AngleUnit.DEGREES);
    }
}

