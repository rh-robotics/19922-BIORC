package org.firstinspires.ftc.teamcode.auton;

import com.pedropathing.follower.Follower;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.auton.pathing.PathLibrary;
import org.firstinspires.ftc.teamcode.auton.pathing.blue.BlueBoxPaths;
import org.firstinspires.ftc.teamcode.auton.pathing.red.RedBoxPaths;
import org.firstinspires.ftc.teamcode.subsystems.Alliance;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;
import org.firstinspires.ftc.teamcode.subsystems.pedro.Constants;

import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

/*
 * ============================================================
 *  HOW THIS AUTO WORKS
 * ============================================================
 *  The robot runs in this order:
 *
 *    START stop        (before path 1)
 *    drive PATH 1      start box -> first shot
 *    STOP 1            shoot
 *    drive PATH 2      -> flower approach
 *    STOP 2            flower down
 *    drive PATH 3      -> into flower
 *    STOP 3            intake
 *    drive PATH 4      -> back out of flower
 *    STOP 4            flower up
 *    drive PATH 5      -> second shot
 *    STOP 5            shoot
 *    drive PATH 6      -> back to box
 *    END stop          (after path 6)
 *
 *  WHERE TO PUT THINGS:
 *    - The paths themselves go in your PathLibrary (e.g. BlueBoxPaths).
 *      getPaths() must return exactly 6 paths, in driving order.
 *    - Anything the robot should DO at a stop goes inside that stop's
 *      method below (startStop, stop1, stop2, ... endStop).
 *
 *  RULES FOR STOP CODE:
 *    - Use pause(ms) instead of sleep(ms). pause() keeps the robot
 *      holding its position while it waits.
 *    - Delete the pause(...) in a stop if you don't want it to wait.
 *    - Leave a stop empty if nothing should happen there.
 * ============================================================
 */
@Autonomous(name = "Primary Auton")
public class PrimaryAuton extends LinearOpMode {
    private Robot robot;
    private Follower follower;
    private Path[] paths;

    private static final int EXPECTED_PATHS = 6;

    @Override
    public void runOpMode() throws InterruptedException {
        robot = new Robot(hardwareMap, telemetry, Alliance.RED);

        PathLibrary pathLibrary = new BlueBoxPaths(); // CHANGE THIS LINE TO CHANGE WHICH PATHS IT FOLLOWS
        paths = pathLibrary.getPaths();

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(RobotConstants.RED_BOX_START_POSE); // CHANGE IF YOU CHANGE THE PATH LIBRARY

        telemetry.addData("Paths loaded", paths.length);
        if (paths.length != EXPECTED_PATHS) {
            telemetry.addLine("WARNING: expected " + EXPECTED_PATHS + " paths!");
        }
        telemetry.addLine("Ready");
        telemetry.update();

        waitForStart();

        // ---------- THE SEQUENCE (you shouldn't need to edit this) ----------
        startStop();

        drivePath(1);
        stop1();

        drivePath(2);
        stop2();

        drivePath(3);
        stop3();

        drivePath(4);
        stop4();

        drivePath(5);
        stop5();

        drivePath(6);
        endStop();

        stopMechanisms(); // everything off at the end
    }

    // ============================================================
    //  STOPS — PUT ROBOT ACTIONS IN HERE
    // ============================================================

    /** Runs BEFORE path 1. */
    private void startStop() {
        // nothing yet
    }

    /** Runs BETWEEN path 1 and path 2 (at first shot). */
    private void stop1() {
        robot.launcher.setLaunching(true);
        robot.transfer.setRunning(true);
        pause(3000);
        robot.launcher.setLaunching(false);
        robot.transfer.setRunning(false);
    }

    /** Runs BETWEEN path 2 and path 3 (at flower approach). */
    private void stop2() {
        //down flower
        pause(1000);
    }

    /** Runs BETWEEN path 3 and path 4 (inside flower). */
    private void stop3() {
        robot.intake.setRunning(true);
        pause(1000);
        robot.intake.setRunning(false);
    }

    /** Runs BETWEEN path 4 and path 5 (backed out of flower). */
    private void stop4() {
        //up flower
        pause(1000);
    }

    /** Runs BETWEEN path 5 and path 6 (at second shot). */
    private void stop5() {
        robot.launcher.setLaunching(true);
        robot.transfer.setRunning(true);
        pause(3000);
        robot.launcher.setLaunching(false);
        robot.transfer.setRunning(false);
    }

    /** Runs AFTER path 6 (parked in box). */
    private void endStop() {
        // nothing yet
    }

    // ============================================================
    //  HELPERS — you shouldn't need to edit below here
    // ============================================================

    /** Drives path number n (1 to 6) and waits until it's done. */
    private void drivePath(int n) {
        if (!opModeIsActive() || n > paths.length) return;

        schedule(follow(follower, paths[n - 1])); // paths[] starts at 0, so path 1 is paths[0]

        // do/while so the command runs at least once before checking if it's done
        do {
            follower.update();
            Scheduler.execute();
            telemetry.addData("Driving path", "%d / %d", n, paths.length);
            telemetry.update();
        } while (opModeIsActive() && follower.mode() == Follower.Mode.FOLLOW);
    }

    /** Waits ms milliseconds while keeping the robot holding position. Use instead of sleep(). */
    private void pause(long ms) {
        ElapsedTime timer = new ElapsedTime();
        while (opModeIsActive() && timer.milliseconds() < ms) {
            follower.update();
            Scheduler.execute();
        }
    }

    /** Turns off launcher, intake, and transfer. */
    private void stopMechanisms() {
        robot.launcher.setLaunching(false);
        robot.intake.setRunning(false);
        robot.transfer.setRunning(false);
    }
}