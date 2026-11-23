package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FeederSubsystem extends SubsystemBase {

    public DcMotorEx feeder;

    public FeederSubsystem(HardwareMap hwMap){
        feeder = hwMap.get(DcMotorEx.class, "feeder");
        feeder.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        feeder.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void setPower(double power){
        feeder.setPower(power);
    }

}
