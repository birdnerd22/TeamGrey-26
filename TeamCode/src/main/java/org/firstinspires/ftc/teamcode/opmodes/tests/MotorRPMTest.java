package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
@TeleOp
public class MotorRPMTest extends OpMode {
    private DcMotorEx testingMotor;

    double currentRPM;

    private final double TICKS_PER_REV = 28.0;  //change if different
    private final double GEAR_RATIO = 1; //change if different again

@Override
    public void init() {
        testingMotor = hardwareMap.get(DcMotorEx.class, "motor");
        testingMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //Change the device name when changing motors

    }

    @Override
    public void loop() {
    currentRPM = getCurrentRPM();
        if (gamepad2.dpad_up) {
            testingMotor.setPower(1.0);
        } else {
            testingMotor.setPower(0.0);
        }

        telemetry.addData("Current RPM", currentRPM);
        telemetry.addData("Motor", testingMotor.getDeviceName());
        telemetry.addData("Velocity", testingMotor.getVelocity());
        telemetry.addData("encoder position", testingMotor.getCurrentPosition());
    }
    public double getCurrentRPM(){
        double ticksPerSec = (testingMotor.getVelocity());
        double motorRPM = (ticksPerSec * 60.0) / TICKS_PER_REV;
        return motorRPM * GEAR_RATIO;
    }
}
