package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class BlockerSubsystem extends SubsystemBase {

    private Servo blocker;

    public BlockerSubsystem(HardwareMap hwMap){
        blocker = hwMap.get(Servo.class, "blocker");
        blocker.setDirection(Servo.Direction.FORWARD);
    }

    public void setPosition(double position){
        blocker.setPosition(position);
    }
}
