
package org.firstinspires.ftc.teamcode.opmodes.shooterfunctions;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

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

    // Dashboard adjustable variables
    public static double targetRPM = 4000;

    public static double kP = 0;
    public static double kI = 0;
    public static double kD = 0;
    public static double kF = 0;

    @Override
    public void init() {

        shooterSubsystem = new ShooterSubsystem(hardwareMap);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        feederSubsystem = new FeederSubsystem(hardwareMap);

        shooterRPMCommand = new ShooterRPMCommand(shooterSubsystem, gamepad2);
        feederCommand = new FeederCommand(feederSubsystem, gamepad2);
        intakeCommand = new IntakeCommand(intakeSubsystem, gamepad2);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void loop() {
        feederCommand.execute();
        intakeCommand.execute();

        ShooterSubsystem.kP = kP;
        ShooterSubsystem.kD = kD;
        ShooterSubsystem.kF = kF;

        if (gamepad2.dpad_left) {
            shooterSubsystem.runToRPM(targetRPM);
        }

        telemetry.addData("Target RPM", targetRPM);
        telemetry.addData("Current RPM", shooterSubsystem.getCurrentRPM());

        telemetry.update();
    }
}
