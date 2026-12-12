package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {
    public boolean running = false;
    DcMotorEx transfer;

    public Transfer(HardwareMap hardwareMap) {
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");
    }

    public void setRunning(boolean running) {
        this.running = running;
        if (running) {
            transfer.setPower(1);
        } else {
            transfer.setPower(0);
        }
    }

    public boolean isRunning() {
        return running;
    }
}
