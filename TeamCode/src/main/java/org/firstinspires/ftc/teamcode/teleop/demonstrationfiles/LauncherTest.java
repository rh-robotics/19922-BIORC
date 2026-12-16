package org.firstinspires.ftc.teamcode.teleop.demonstrationfiles;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@Config
@TeleOp(name="Launcher Test")
public class LauncherTest extends OpMode {
    Servo hood, selector;
    DcMotor launch;

    public static double hoodPos = 0;
    public static double selectorPos = 0;
    public static double launchPower = 0;

    @Override
    public void init() {
        launch = hardwareMap.get(DcMotor.class, "launcher");
        hood = hardwareMap.get(Servo.class, "launchHood");
        selector = hardwareMap.get(Servo.class, "launchArticulator");

        launch.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    public void loop() {
        launch.setPower(launchPower);
        hood.setPosition(hoodPos);
        selector.setPosition(selectorPos);
    }
}
