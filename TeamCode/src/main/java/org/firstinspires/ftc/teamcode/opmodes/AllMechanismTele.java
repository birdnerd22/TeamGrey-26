package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.config.Config;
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
import org.firstinspires.ftc.teamcode.subsystems.PIDdriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;
@TeleOp
@Config
public class AllMechanismTele extends OpMode {
    IntakeSubsystem intakeSubsystem;
   // DriveSubsystem driveSubsystem;
    PIDdriveSubsystem piddrivesubsystem;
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
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(8);//8 is blue alliance 9 is red
         piddrivesubsystem = new PIDdriveSubsystem(hardwareMap);
         intakeSubsystem = new IntakeSubsystem(hardwareMap);
         shooterSubsystem = new ShooterSubsystem(hardwareMap);
         feederSubsystem = new FeederSubsystem(hardwareMap);
        driveCommand = new RobotCentricCommand(piddrivesubsystem, gamepad1);
        //autoAlignCommand = new AutoAlignCommand(piddrivesubsystem, limelight);
        intakeCommand = new IntakeCommand(intakeSubsystem, gamepad2);
        shooterRPMCommand = new ShooterRPMCommand(shooterSubsystem, gamepad2);
        shootPowerCommand = new ShootPowerCommand(shooterSubsystem, gamepad2);
        feederCommand = new FeederCommand(feederSubsystem, gamepad2);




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
            //autoAlignCommand.execute();
        }

        telemetry.addData("Shooter RPM", shooterSubsystem.getCurrentRPM());
        telemetry.addData("Robot X", piddrivesubsystem.getPosX());
        telemetry.addData("Robot Y", piddrivesubsystem.getPosY());
        telemetry.addData("Robot Heading", piddrivesubsystem.getHeading());
    }
}
