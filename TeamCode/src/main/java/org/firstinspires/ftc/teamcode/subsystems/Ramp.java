package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Ramp {
    Servo ramp;
    public Ramp(HardwareMap hardwareMap) {
        ramp = hardwareMap.get(Servo.class, "ramp");
    }

    public void rampDown() {
        ramp.setPosition(RobotConstants.rampDownPosition);
    }

    public void rampUp() {
        ramp.setPosition(RobotConstants.rampUpPosition);
    }
}
