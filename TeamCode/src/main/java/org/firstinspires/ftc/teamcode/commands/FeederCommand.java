package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.subsystems.FeederSubsystem;

public class FeederCommand extends CommandBase {

    FeederSubsystem feederSubsystem;
    Gamepad gamepad;
    public FeederCommand(FeederSubsystem feederSubsystem, Gamepad gamepad){
        this.feederSubsystem = feederSubsystem;
        this.gamepad = gamepad;
        addRequirements(feederSubsystem);

    }
    public void execute(){
        if(gamepad.right_trigger == 1){
            feederSubsystem.setPower(0.8);
        } else if(gamepad.left_trigger == 1){
            feederSubsystem.setPower(-1.0);
        } else {
            feederSubsystem.setPower(0.0);
        }
    }

}
