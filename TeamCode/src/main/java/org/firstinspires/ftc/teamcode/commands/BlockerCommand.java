package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.subsystems.BlockerSubsystem;

public class BlockerCommand extends CommandBase {
    BlockerSubsystem blockerSubsystem;
    Gamepad gamepad;
    private boolean blockerUp;
    public BlockerCommand(BlockerSubsystem blockerSubsystem, Gamepad gamepad){
        this.blockerSubsystem = blockerSubsystem;
        this.gamepad = gamepad;
        addRequirements(blockerSubsystem);
        blockerUp = false;
    }

    public void execute(){
        if(gamepad.rightBumperWasPressed()){
            if(!blockerUp) {
                blockerUp = true;
            } else {
                blockerUp = false;
            }
        }

        if (blockerUp) {
            blockerSubsystem.setPosition(1.0);
        } else {
            blockerSubsystem.setPosition(0.0);
        }
    }
}
