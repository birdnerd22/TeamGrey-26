package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.AutoAlignCommand;
import org.firstinspires.ftc.teamcode.commands.FeederCommand;
import org.firstinspires.ftc.teamcode.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.commands.RobotCentricCommand;
import org.firstinspires.ftc.teamcode.commands.ShooterRPMCommand;
import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.commands.ShootPowerCommand;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;
@TeleOp
public class AllMechanismTele extends OpMode {
    IntakeSubsystem intakeSubsystem;
    DriveSubsystem driveSubsystem;
    ShooterSubsystem shooterSubsystem;
    FeederSubsystem feederSubsystem;
    RobotCentricCommand driveCommand;
    AutoAlignCommand autoAlignCommand;
    IntakeCommand intakeCommand;
    ShooterRPMCommand shooterRPMCommand;
    ShootPowerCommand shootPowerCommand;
    FeederCommand feederCommand;

    Limelight3A limelight;


    @Override
    public void init() {
         driveSubsystem = new DriveSubsystem(hardwareMap);
         intakeSubsystem = new IntakeSubsystem(hardwareMap);
         shooterSubsystem = new ShooterSubsystem(hardwareMap);
         feederSubsystem = new FeederSubsystem(hardwareMap);
        driveCommand = new RobotCentricCommand(driveSubsystem, gamepad1);
        autoAlignCommand = new AutoAlignCommand(driveSubsystem, limelight);
        intakeCommand = new IntakeCommand(intakeSubsystem, gamepad2);
        shooterRPMCommand = new ShooterRPMCommand(shooterSubsystem, gamepad2);
        shootPowerCommand = new ShootPowerCommand(shooterSubsystem, gamepad2);
        feederCommand = new FeederCommand(feederSubsystem, gamepad2);

        limelight.pipelineSwitch(8);//8 is blue alliance 9 is red

    }

    @Override
    public void start() {
        limelight.start();
    }

    @Override
    public void loop() {
        driveCommand.execute();
        intakeCommand.execute();
        shooterRPMCommand.execute();
        feederCommand.execute();

        if (gamepad1.x){
            driveCommand.brake();
        }

        if(gamepad1.y){
            driveCommand.resetIMU();
        }
        if(gamepad1.b){
            autoAlignCommand.execute();
        }

        telemetry.addData("Shooter RPM", shooterSubsystem.getCurrentRPM());
        telemetry.addData("Robot X", driveSubsystem.getPosX());
        telemetry.addData("Robot Y", driveSubsystem.getPosY());
        telemetry.addData("Robot Heading", driveSubsystem.getHeading());
    }
}
