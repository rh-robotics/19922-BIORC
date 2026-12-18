package org.firstinspires.ftc.teamcode.teleop.demonstrationfiles;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@Config
@TeleOp(name="Launcher Test")
public class LauncherTest extends OpMode {
    Servo hood, selector;
    DcMotor launch, transfer, intake;

    public static double hoodPos = 0;
    public static double selectorPos = 0;
    public static double launchPower = 0;
    public static double transferPower = 1;
    public static double intakePower = 0.1;

    @Override
    public void init() {
        launch = hardwareMap.get(DcMotorEx.class, "launcher");
        hood = hardwareMap.get(Servo.class, "launchHood");
        selector = hardwareMap.get(Servo.class, "launchActuator");
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");
        intake = hardwareMap.get(DcMotorEx.class, "intake");

        launch.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    public void loop() {
        launch.setPower(launchPower);
        hood.setPosition(hoodPos);
        selector.setPosition(selectorPos);

        transfer.setPower(transferPower);
        intake.setPower(intakePower);
    }
}
