package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.subsystems.PIDdriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.RobotCentricSubsystem;

public class DriveCommand extends CommandBase {
    //DriveSubsystem driveSubsystem;
    RobotCentricSubsystem robotCentricSubsystem;
    Gamepad gamepad;

    public DriveCommand(RobotCentricSubsystem robotCentricSubsystem, Gamepad gamepad){
        this.robotCentricSubsystem = robotCentricSubsystem;
        this.gamepad = gamepad;
        addRequirements(robotCentricSubsystem);
    }

    public void execute(){
        robotCentricSubsystem.drive(gamepad.left_stick_x, gamepad.left_stick_y, -gamepad.right_stick_x);

    }

    public void brake (){
        robotCentricSubsystem.stop();
    }

    public void resetIMU(){
        robotCentricSubsystem.resetHeading();
    }

}
