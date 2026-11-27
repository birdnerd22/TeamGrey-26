package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.RobotCentricCommand;
import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.PIDdriveSubsystem;

@TeleOp
@Disabled
public class DriveOpmode extends OpMode {

    PIDdriveSubsystem piddriveSubsystem;
    RobotCentricCommand driveCommand;

    @Override
    public void init() {
        DriveSubsystem driveSubsystem = new DriveSubsystem(hardwareMap);
        driveCommand = new RobotCentricCommand(piddriveSubsystem, gamepad1);

    }

    @Override
    public void loop() {
        driveCommand.execute();

    }
}
