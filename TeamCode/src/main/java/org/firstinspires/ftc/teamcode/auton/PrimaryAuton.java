package org.firstinspires.ftc.teamcode.auton;

import org.firstinspires.ftc.teamcode.auton.doubleShoot.DoubleShoot;
import org.firstinspires.ftc.teamcode.auton.park.Park;
import org.firstinspires.ftc.teamcode.auton.singleShot.SingleShot;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.subsystems.Alliance;
import org.firstinspires.ftc.teamcode.subsystems.GameConstants;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.pedro.Constants;

import com.pedropathing.follower.Follower;

import com.pedropathing.ivy.Scheduler;

@Autonomous(name = "Primary Auton")
public class PrimaryAuton extends OpMode {
    Robot robot;
    private Follower follower;
    private String[] autons;
    private StartConfig[] positions;

    // Menu Stuff
    private int autonIndex = 0;
    private int posIndex = 0;
    private int step = 0;
    private boolean prevUp, prevDown, prevCircle, prevSquare;

    // Auton Classes
    DoubleShoot doubleShoot;
    Park park;
    SingleShot singleShot;

    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry);

        follower = Constants.create(hardwareMap);

        doubleShoot = new DoubleShoot(robot, follower);
        park = new Park(robot, follower);
        singleShot = new SingleShot(robot, follower);

        autons = new String[]{"Double Shoot", "Single Shot", "Park"};
        positions = new StartConfig[]{StartConfig.RED_AUDIENCE, StartConfig.RED_SCREEN, StartConfig.BLUE_AUDIENCE, StartConfig.BLUE_SCREEN};

        Scheduler.reset();
    }

    @Override
    public void init_loop() {
        // 0: picking auton, 1: picking position, 2: locked in

        // edge detection: only react on the press, not while held
        boolean up = gamepad1.dpad_up && !prevUp;
        boolean down = gamepad1.dpad_down && !prevDown;
        boolean a = gamepad1.right_bumper && !prevCircle;
        boolean b = gamepad1.left_bumper && !prevSquare;
        prevUp = gamepad1.dpad_up;
        prevDown = gamepad1.dpad_down;
        prevCircle = gamepad1.right_bumper;
        prevSquare = gamepad1.left_bumper;

        if (step == 0) {
            if (up)   {autonIndex = (autonIndex - 1 + autons.length) % autons.length;}
            if (down) {autonIndex = (autonIndex + 1) % autons.length;}
            if (a)    {step = 1;}
        } else if (step == 1) {
            if (up)   {posIndex = (posIndex - 1 + positions.length) % positions.length;}
            if (down) {posIndex = (posIndex + 1) % positions.length;}
            if (a)    {step = 2;}
            if (b)    {step = 0;}
        } else {
            if (b)    {step = 1;}
        }

        if (step == 0) {
            telemetry.addLine("SELECT AUTON  (dpad up/down, Right Bumper = next)");
            for (int i = 0; i < autons.length; i++) {
                telemetry.addLine((i == autonIndex ? ">> " : "   ") + autons[i]);
            }
        } else if (step == 1) {
            telemetry.addLine("SELECT START POSITION  (dpad up/down, Right Bumper = confirm, Left Bumper = back)");
            for (int i = 0; i < positions.length; i++) {
                telemetry.addLine((i == posIndex ? ">> " : "   ") + positions[i]);
            }
        } else {
            telemetry.addLine("READY ✔  (Left Bumper to change)");
            telemetry.addData("Auton: ", autons[autonIndex]);
            telemetry.addData("Starting Position: ", positions[posIndex]);
        }

        super.init_loop();
    }

    @Override
    public void start() {
        if (positions[posIndex] == StartConfig.RED_SCREEN || positions[posIndex] == StartConfig.RED_AUDIENCE)
        {robot.setAlliance(Alliance.RED);} else {robot.setAlliance(Alliance.BLUE);}


        switch (autons[autonIndex]) {
            case "Double Shoot":
                doubleShoot.setStartConfig(positions[posIndex]);
                doubleShoot.run();
                break;

            case "Single Shot":
                singleShot.setStartConfig(positions[posIndex]);
                singleShot.run();
                break;

            case "Park":
                park.setStartConfig(positions[posIndex]);
                park.run();
                break;

            default:
                break;
        }
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
}

