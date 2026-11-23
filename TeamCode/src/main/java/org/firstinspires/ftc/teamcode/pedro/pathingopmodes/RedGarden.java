package org.firstinspires.ftc.teamcode.pedro.pathingopmodes;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.commands.ShooterRPMCommand;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;

@Autonomous(name = "Red Gardenside", group = "Autonomous")
    public class RedGarden extends LinearOpMode {

        private Follower follower;

        IntakeSubsystem intakeSubsystem;
        ShooterSubsystem shooterSubsystem;
        private double timer = 0;

        private double shooterRPM;

        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(58.5552, 3.8988, 90);
        private final Pose turn = poseFactory.of(35.4269, 4.0044, 180);
        private final Pose gardenStart = poseFactory.of(35.4269, 4.0044, 180);
        private final Pose garden = poseFactory.of(2.524, 3.8845, 180);
        private final Pose backToShooterStart = poseFactory.of(2.524, 3.8845, 180);
        private final Pose backToShooter = poseFactory.of(57.9237, 3.7204, 90);
        private final Pose park = poseFactory.of(6.1545, 97.9249, 96.6726);
        private final Pose parkControl1 = poseFactory.of(12.0386, 47.6282, 0);

        // ------------ Command Builders ----------------------
    Command intakeCommand = Command.build().setExecute(() -> {
        intakeSubsystem.setPower(1.0);
        }).setDone(() -> timer >= 6).setEnd(endCondition -> intakeSubsystem.setPower(0.0)
        );

    Command shootCommand = Command.build().setExecute(() -> {
        shooterSubsystem.runToRPM(4000);
    }).setDone(() -> timer >= 11).setEnd(endCondition -> shooterSubsystem.stop());

    Command stopShooter = Command.build().setExecute(() -> {
        shooterSubsystem.stop();
    }).setDone(() -> shooterRPM < 100);

        // Autonomous routine
        public Command autoRoutine() {
            return sequential(
                    shootCommand.raceWith(waitMs(2000)),
                    follow(follower, turn()),
                    follow(follower, garden()).raceWith(intakeCommand),
                    follow(follower, backToShooter()),
                    shootCommand.raceWith(waitMs(2000)),
                    follow(follower, park())
            );
        }

        @Override
        public void runOpMode() {
            Scheduler.reset();
            follower = Constants.create(hardwareMap);
            follower.setPose(start);
            follower.update();
            intakeSubsystem = new IntakeSubsystem(hardwareMap);
            shooterSubsystem = new ShooterSubsystem(hardwareMap);

            waitForStart();
            schedule(autoRoutine());

            while (opModeIsActive()) {
                follower.update();
                Scheduler.execute();
                timer = getRuntime();
                shooterRPM = shooterSubsystem.getCurrentRPM();

                telemetry.addData("x", follower.pose().x());
                telemetry.addData("y", follower.pose().y());
                telemetry.addData("heading", follower.pose().heading());
                telemetry.addData("Elapsed Time", timer);
                telemetry.addData("Shooter RPM", shooterRPM);

                if (follower.currentPath() != null) {
                    telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                    telemetry.addData("Path number", follower.pathIndex());
                }

                telemetry.update();
            }
        }

        public Path turn() {
            return Paths.line(start, turn).linear(start, turn);
        }

        public Path garden() {
            return Paths.line(gardenStart, garden).linear(gardenStart, garden);
        }

        public Path backToShooter() {
            return Paths.line(backToShooterStart, backToShooter).linear(backToShooterStart, backToShooter);
        }

        public Path park() {
            return Paths.curve(backToShooter, parkControl1, park).tangent();
        }
}


