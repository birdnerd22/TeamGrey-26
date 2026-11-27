package org.firstinspires.ftc.teamcode.opmodes.shooterfunctions;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.FeederCommand;
import org.firstinspires.ftc.teamcode.commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.commands.ShooterRPMCommand;
import org.firstinspires.ftc.teamcode.subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;
@Config
@TeleOp
public class ShooterRPMOpmode extends OpMode {

    ShooterSubsystem shooterSubsystem;
    ShooterRPMCommand shooterRPMCommand;
    IntakeSubsystem intakeSubsystem;
    FeederSubsystem feederSubsystem;
    IntakeCommand intakeCommand;
    FeederCommand feederCommand;

    public static double target = 4000;
    @Override
    public void init() {
        shooterSubsystem = new ShooterSubsystem(hardwareMap);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        feederSubsystem = new FeederSubsystem(hardwareMap);
        shooterRPMCommand = new ShooterRPMCommand(shooterSubsystem, gamepad2);
        feederCommand = new FeederCommand(feederSubsystem, gamepad2);
        intakeCommand = new IntakeCommand(intakeSubsystem, gamepad2);

    }

    @Override
    public void loop() {
        shooterRPMCommand.execute();
        feederCommand.execute();
        intakeCommand.execute();

        if(gamepad2.a){
            shooterSubsystem.runToRPM(target);
        }

        telemetry.addData("Current RPM", shooterSubsystem.getCurrentRPM());
        telemetry.addData("Target RPM", target);

    }
}
