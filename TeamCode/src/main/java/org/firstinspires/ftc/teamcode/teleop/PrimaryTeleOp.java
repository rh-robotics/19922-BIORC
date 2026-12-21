package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Alliance;
import org.firstinspires.ftc.teamcode.subsystems.Robot;

@TeleOp(name = "Primary TeleOp")
public class PrimaryTeleOp extends OpMode {
    Robot robot;

    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry);
        robot.setAlliance(Alliance.TESTING);
    }

    @Override
    public void loop() {
        robot.loop(gamepad1, telemetry);
        robot.test(gamepad2, telemetry);
        robot.printGameControls(telemetry);
    }
}
