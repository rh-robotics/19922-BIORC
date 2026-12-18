package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.concurrent.TimeUnit;

public class Transfer {
    public boolean running = false;
    private final DcMotorEx transfer;
    private ElapsedTime timer;
    private double jerkBackTime = 0;

    public Transfer(HardwareMap hardwareMap) {
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");

        timer = new ElapsedTime();
    }

    public void setRunning(boolean running) {
        this.running = running;

        update();
    }

    public boolean isRunning() {
        return running;
    }

    public void jerkBack(double time) {
        jerkBackTime = time;
        timer.reset();
    }

    public void update() {
        if (timer.time(TimeUnit.SECONDS) < jerkBackTime) { // jerk back takes priority
            transfer.setPower(-0.1);
        } else if (running) {
            transfer.setPower(0.3);
        } else {
            transfer.setPower(0);
        }
    }
}
