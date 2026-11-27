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
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;

import java.util.Timer;
@Disabled
@Autonomous(name = "ForwardBack", group = "Autonomous")

    public class ForwardBack extends LinearOpMode {

        private Follower follower;
        IntakeSubsystem intakeSubsystem;

        private double timer = 0;

        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(29.0826, 6.1977, 90);
        private final Pose forward = poseFactory.of(29.943, 67.8979, 89.2011);
        private final Pose back = poseFactory.of(29.0288, 5.5927, 89.1594);

        // ------------------- Command Builds -----------------
        Command intakeCommand = Command.build().setExecute(() -> {
            //where the robot does the thing(like intake or shoot)
            intakeSubsystem.setPower(1.0);
        }).setEnd(endCondition -> intakeSubsystem.setPower(0.0)
                )//what happens when the command is done(usually stop intaking)
                .setDone(()-> timer > 5);//what triggers the end of the command

        // Autonomous routine
        public Command autoRoutine() {
            return sequential(
                    follow(follower, forward()).raceWith(intakeCommand),
                    follow(follower, back())
            );
        }

        @Override
        public void runOpMode() {
            Scheduler.reset();
            follower = Constants.create(hardwareMap);
            follower.setPose(start);
            follower.update();

            intakeSubsystem = new IntakeSubsystem(hardwareMap);
            timer = getRuntime();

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

        public Path forward() {
            return Paths.line(start, forward).tangent();
        }

        public Path back() {
            return Paths.line(forward, back).reverseTangent();
        }
    }


