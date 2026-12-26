package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Transfer {
    public boolean running = false;
    private final DcMotorEx transfer;
    private final ElapsedTime timer;

    private double jerkBackTime = 0; // seconds running backward
    private double pauseTime = 0;    // seconds stopped AFTER the jerk back, before feeding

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

    public void jerkBackThenPause(double jerkTime, double pauseTime) {
        this.jerkBackTime = jerkTime;
        this.pauseTime = pauseTime;
        timer.reset();
    }

    public void jerkBack(double time) {
        jerkBackThenPause(time, 0);
    }

    public void pauseFeed(double time) {
        jerkBackThenPause(0, time);
    }

    public void update() {
        double t = timer.seconds();

        if (t < jerkBackTime) {                         // 1. jerk back
            transfer.setPower(-0.1);
        } else if (t < jerkBackTime + pauseTime) {      // 2. pause (stopped)
            transfer.setPower(0);
        } else if (running) {                           // 3. feed
            transfer.setPower(0.3);
        } else {
            transfer.setPower(0);
        }
    }
}