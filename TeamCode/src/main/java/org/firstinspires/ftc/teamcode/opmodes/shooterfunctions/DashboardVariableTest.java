
package org.firstinspires.ftc.teamcode.opmodes.shooterfunctions;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@Config
@TeleOp(name = "Dashboard Variable Test")
public class DashboardVariableTest extends OpMode {

    public static double targetRPM = 4000;

    @Override
    public void init() {

        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );

        telemetry.addLine("Dashboard Test Initialized");
        telemetry.update();
    }

    @Override
    public void loop() {

        telemetry.addData("Target RPM", targetRPM);
        telemetry.addData("Test Value", targetRPM * 2);

        telemetry.addData("Class Name", this.getClass().getName());

        telemetry.update();
    }
}
