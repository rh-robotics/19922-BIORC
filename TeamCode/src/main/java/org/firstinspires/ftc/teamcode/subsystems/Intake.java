package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    public boolean running = false;
    public boolean rejecting = false;
    DcMotorEx intake;

    public Intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
    }

    public void changeIntakeState(boolean change) {
        if (change) {
            running = !running;
        }

        update();
    }

    public void setReject(boolean rejecting) {
        this.rejecting = rejecting;
    }

    public void update() {
        if (rejecting) {
            intake.setPower(-1);
        } else if (running) {
            intake.setPower(1);
        } else {
            intake.setPower(0);
        }
    }

    public boolean isRunning() {
        return running;
    }

    public double getVelocity() {
        return intake.getVelocity();
    }
}
