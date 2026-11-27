package org.firstinspires.ftc.teamcode.commands;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;

public class ShooterRPMCommand extends CommandBase {

    ShooterSubsystem shooterSubsystem;
    private Gamepad gamepad;
    double targetRPM;
    double tolerance = 300;

    public static double target = 4000;

    public  ShooterRPMCommand(ShooterSubsystem shooterSubsystem, Gamepad gamepad){
        this.shooterSubsystem = shooterSubsystem;
        this.gamepad = gamepad;
        addRequirements(shooterSubsystem);
    }

    @Override
    public void execute() {
        if(gamepad.dpad_up){
            shooterSubsystem.runToRPM(4000); //from the wall
            targetRPM = 4000;
        } else if(gamepad.dpad_right) {
            shooterSubsystem.runToRPM(4250); //from the corner
            targetRPM = 4250;
        }else if(gamepad.dpad_down) {
            shooterSubsystem.runToRPM(3500);  //close up(1 tile)
            targetRPM = 3500;
        }else if(gamepad.dpad_left){
            shooterSubsystem.runToRPM(target); //idk yet
        } else{
            shooterSubsystem.stop();
        }

        if(Math.abs(shooterSubsystem.getCurrentRPM() - targetRPM) <= tolerance && shooterSubsystem.getCurrentRPM() != 0){
            gamepad.rumble(1500);
        }
    }

    public void end(){
        shooterSubsystem.stop();
    }
}
