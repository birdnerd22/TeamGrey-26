package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;

public class ShooterRPMCommand extends CommandBase {

    ShooterSubsystem shooterSubsystem;
    private Gamepad gamepad;

    public  ShooterRPMCommand(ShooterSubsystem shooterSubsystem, Gamepad gamepad){
        this.shooterSubsystem = shooterSubsystem;
        this.gamepad = gamepad;
        addRequirements(shooterSubsystem);
    }

    @Override
    public void execute() {
        if(gamepad.left_bumper && !gamepad.right_bumper){
            shooterSubsystem.runToRPM(3000);
        } else if(gamepad.right_bumper && !gamepad.left_bumper){
            shooterSubsystem.runToRPM(4000);
        } else{
            shooterSubsystem.stop();
        }
    }

    public void end(){
        shooterSubsystem.stop();
    }
}
