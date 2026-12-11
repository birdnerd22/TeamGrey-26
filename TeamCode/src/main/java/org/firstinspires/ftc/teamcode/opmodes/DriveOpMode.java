package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.DriveCommand;
import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.RobotCentricSubsystem;
@TeleOp
public class DriveOpMode extends OpMode {

    RobotCentricSubsystem driveSubsystem;
    DriveCommand driveCommand;

    @Override
    public void init() {
        driveSubsystem = new RobotCentricSubsystem(hardwareMap);
        driveCommand = new DriveCommand(driveSubsystem, gamepad1);

    }

    @Override
    public void loop() {
        driveCommand.execute();

    }
}
