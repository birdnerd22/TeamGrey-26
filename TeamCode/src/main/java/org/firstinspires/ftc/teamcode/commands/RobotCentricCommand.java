package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.PIDdriveSubsystem;

public class RobotCentricCommand extends CommandBase {
    //DriveSubsystem driveSubsystem;
    PIDdriveSubsystem piddriveSubsystem;
    Gamepad gamepad;

    public RobotCentricCommand(PIDdriveSubsystem piddriveSubsystem, Gamepad gamepad){
        this.piddriveSubsystem = piddriveSubsystem;
        this.gamepad = gamepad;
        addRequirements(piddriveSubsystem);
    }

    public void execute(){
        piddriveSubsystem.setMotors(-gamepad.left_stick_y, gamepad.left_stick_x, gamepad.right_stick_x);

    }

    public void brake (){
        piddriveSubsystem.brake();
    }

    public void resetIMU(){
        piddriveSubsystem.resetIMU();
    }

}
