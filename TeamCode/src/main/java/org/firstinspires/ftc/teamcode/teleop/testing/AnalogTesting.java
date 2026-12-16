package org.firstinspires.ftc.teamcode.teleop.testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Analog Testing")
public class AnalogTesting extends OpMode {
    private AnalogInput port0;
    private AnalogInput port1;
    private Servo testServo;

    @Override
    public void init() {
        port0 = hardwareMap.get(AnalogInput.class, "port0");
        port1 = hardwareMap.get(AnalogInput.class, "port1");

        testServo = hardwareMap.get(Servo.class, "testServo");
    }

    @Override
    public void loop() {
        telemetry.addData("port 0", port0.getVoltage());
        telemetry.addData("port 1", port1.getVoltage());

        testServo.setPosition(0.5);
    }
}
