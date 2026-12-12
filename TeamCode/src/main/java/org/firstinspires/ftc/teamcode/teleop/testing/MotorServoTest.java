package org.firstinspires.ftc.teamcode.teleop.testing;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@Config
@TeleOp(name="Motor Servo Test", group="testing")
public class MotorServoTest extends OpMode {
    DcMotorEx testMotor;
    CRServo testServo;
    DcMotor testMotor2;

    public static double motor1Power = 0;
    public static double motor2Power = 0;
    public static double servoPower = 0;

    @Override
    public void init() {
        testMotor = hardwareMap.get(DcMotorEx.class, "testMotor");
        testMotor2 = hardwareMap.get(DcMotorEx.class, "testMotor2");
        testServo = hardwareMap.get(CRServo.class, "testServo");
    }

    @Override
    public void loop() {
        testMotor.setPower(motor1Power);
        testMotor2.setPower(motor2Power);
        testServo.setPower(servoPower);
        telemetry.addData("RPM", testMotor.getVelocity(AngleUnit.DEGREES) / 360);
    }
}