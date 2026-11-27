package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.RobotCentricCommand;
import org.firstinspires.ftc.teamcode.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.PIDdriveSubsystem;

@TeleOp
@Disabled
public class IntakeDrive extends OpMode {

    IntakeCommand intake;
    IntakeSubsystem intakeSubsystem;

    PIDdriveSubsystem piddrivesubsystem;
    RobotCentricCommand drive;

    @Override
    public void init() {
        IntakeSubsystem intakeSubsystem = new IntakeSubsystem(hardwareMap);
        DriveSubsystem driveSubsystem = new DriveSubsystem(hardwareMap);
        drive = new RobotCentricCommand(piddrivesubsystem, gamepad1);
        intake = new IntakeCommand(intakeSubsystem, gamepad1);


    }

    @Override
    public void loop() {
        intake.execute();
        drive.execute();

        if(gamepad1.x){
            drive.brake();
        }


    }
}
