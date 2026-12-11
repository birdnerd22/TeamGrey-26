package org.firstinspires.ftc.teamcode.opmodes.tests;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.AutoAlignCommand;
import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
@TeleOp
@Disabled
public class LimelightAlignTest extends OpMode {

    DriveSubsystem driveSubsystem;
    Limelight3A limelight;
    AutoAlignCommand autoAlignCommand;
    LLResult llResult;

    @Override
    public void init() {
        driveSubsystem = new DriveSubsystem(hardwareMap);
        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        limelight.pipelineSwitch(8);
        limelight.start();

        autoAlignCommand = new AutoAlignCommand(driveSubsystem, limelight);

    }

    @Override
    public void loop() {
        llResult = limelight.getLatestResult();
        if(gamepad1.a){
            autoAlignCommand.execute();
        }

        telemetry.addData("Tx", llResult.getTx());
        telemetry.addData("Ty", llResult.getTy());
        telemetry.addData("Ta", llResult.getTa());
        telemetry.addData("Has Valid target", llResult.isValid());

    }
}
