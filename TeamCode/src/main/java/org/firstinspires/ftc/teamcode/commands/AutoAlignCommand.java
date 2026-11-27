package org.firstinspires.ftc.teamcode.commands;

import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;

public class AutoAlignCommand extends CommandBase {

    DriveSubsystem driveSubsystem;
    private PIDController pid;
    private Limelight3A limelight;

    private LLResult llResult;

    public AutoAlignCommand(DriveSubsystem driveSubsystem, Limelight3A limelight){
        this.driveSubsystem = driveSubsystem;
        this.limelight = limelight;

        pid = new PIDController(0.09, 0, 0.0005);
        addRequirements(driveSubsystem);
    }

    @Override
    public void execute() {
       llResult = limelight.getLatestResult();

       if(llResult == null || !llResult.isValid()){
           driveSubsystem.setMotors(0,0,0);
           return;
       }

       double tx = llResult.getTx();
       double strafe = pid.calculate(tx, 0);

       strafe = Range.clip(strafe, -0.7, 0.7);

       driveSubsystem.setMotors(0, -strafe, 0);
    }

    public void end(boolean interrupted){
        driveSubsystem.setMotors(0, 0, 0);
    }
}
