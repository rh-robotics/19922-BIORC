package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Primary TeleOp")
public class PrimaryTeleOp extends OpMode {

    @Override
    public void init() {
        telemetry.addData("Status", "Initializing");
        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void loop() {

    }
}
