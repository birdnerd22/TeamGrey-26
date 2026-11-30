package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class MotorRPMTest extends OpMode {
private DcMotorEx testingMotor;

    private final double TICKS_PER_REV = 28.0;  //change if different
    private final double GEAR_RATIO = 1; //change if different again
    public double getCurrentRPM(){
        double ticksPerSec = (testingMotor.getVelocity());
        double motorRPM = (ticksPerSec * 60.0) / TICKS_PER_REV;
        return motorRPM * GEAR_RATIO;
    }
@Override
    public void init() {
        testingMotor = hardwareMap.get(DcMotorEx.class, "intake");
        //Change the device name when changing motors

    }

    @Override
    public void loop() {
        if (gamepad2.dpad_up) {
            testingMotor.setPower(1.0);
        } else {
            testingMotor.setPower(0.0);
        }

        telemetry.addData("Current RPM", getCurrentRPM());
        telemetry.addData("Motor", testingMotor.getDeviceName());
    }
}
