package org.firstinspires.ftc.teamcode.teleop.demonstrationfiles;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.internal.system.AppUtil;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Increment File Number", group = "Linear Opmode")
public class HoodDestruction extends LinearOpMode {
    Servo servo;
    double startPos = 0.1;
    double endPos = 0.41;

    @Override
    public void runOpMode() {
        File file = new File("/sdcard/FIRST/hoodDestructionCount.txt");

        waitForStart();
        servo = hardwareMap.get(Servo.class, "testServo");

        while (opModeIsActive()) {
            int number = 0;

            if (file.exists()) {
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    String line = reader.readLine();
                    if (line != null && !line.trim().isEmpty()) {
                        number = Integer.parseInt(line.trim());
                    }
                } catch (IOException | NumberFormatException e) {
                    telemetry.addData("Error reading file", e.getMessage());
                }
            }

            servo.setPosition(startPos);
            sleep(500);
            servo.setPosition(endPos);

            number += 1;

            try (PrintWriter writer = new PrintWriter(new FileWriter(file, false))) {
                writer.println(number);
            } catch (IOException e) {
                telemetry.addData("Error writing file", e.getMessage());
            }

            telemetry.addData("Updated Number", number);
            telemetry.update();

            sleep(500);
        }
    }
}