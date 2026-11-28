package org.firstinspires.ftc.teamcode.pedro.pathingopmodes;


import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.commands.FeederCommand;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.FeederSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;

@Autonomous(name = "Top Red Auto", group = "Autonomous")
    public class RedTopComplete extends LinearOpMode {

        private Follower follower;

        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(59.8402, 133.0077, -90);
        private final Pose path1 = poseFactory.of(9.9411, 105.2379, 0);
        private final Pose path1Control1 = poseFactory.of(51.775, 95.7688, 0);

        ShooterSubsystem shooterSubsystem;
        IntakeSubsystem intakeSubsystem;
        FeederSubsystem feederSubsystem;

        private double timer = 0;

    Command shootCommand = Command.build().setExecute(() ->{
        shooterSubsystem.runToRPM(3550);
    }).setDone(() -> timer > 8).setEnd(endCondition -> shooterSubsystem.stop());

    Command cycleCommand = Command.build().setExecute(() ->{
        intakeSubsystem.setPower(1.0);
        feederSubsystem.setPower(1.0);
    }).setEnd(endCondition ->
    {intakeSubsystem.setPower(0.0);feederSubsystem.setPower(0.0);}).setDone(() -> timer > 8);

        // Autonomous routine
        public Command autoRoutine() {
            return sequential(
                    shootCommand.raceWith(waitMs(2000)),
                    shootCommand.raceWith(waitMs(5000), cycleCommand),
                    follow(follower, path1())
            );
        }

        @Override
        public void runOpMode() {
            Scheduler.reset();
            follower = Constants.create(hardwareMap);
            follower.setPose(start);
            follower.update();
            shooterSubsystem = new ShooterSubsystem(hardwareMap);
            intakeSubsystem = new IntakeSubsystem(hardwareMap);
            feederSubsystem = new FeederSubsystem(hardwareMap);
            waitForStart();
            schedule(autoRoutine());

            while (opModeIsActive()) {
                follower.update();
                Scheduler.execute();
                timer = getRuntime();

                telemetry.addData("x", follower.pose().x());
                telemetry.addData("y", follower.pose().y());
                telemetry.addData("heading", follower.pose().heading());

                if (follower.currentPath() != null) {
                    telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                    telemetry.addData("Path number", follower.pathIndex());
                }

                telemetry.update();
            }
        }

        public Path path1() {
            return Paths.curve(start, path1Control1, path1).linear(start, path1);
        }
    }


