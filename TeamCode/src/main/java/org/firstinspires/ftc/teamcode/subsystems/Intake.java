package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.concurrent.TimeUnit;

public class Intake {
    public boolean running = false;
    public boolean rejecting = false;
    DcMotorEx intake;
    private ElapsedTime timer = new ElapsedTime();
    private double jerkBackTime = 0;

    public Intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
    }

    public void changeIntakeState(boolean change) {
        if (change) {
            running = !running;

            if (!running) {
                setJerkBackTime(0.01);
            }
        }

        update();
    }

    public void setRunning(boolean running) {
        this.running = running;

        update();
    }

    public void setJerkBackTime(double time) {
        timer.reset();
        jerkBackTime = time;
    }

    public void setReject(boolean rejecting) {
        this.rejecting = rejecting;
    }

    public void update() {
        if (rejecting || timer.time(TimeUnit.SECONDS) < jerkBackTime) {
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
