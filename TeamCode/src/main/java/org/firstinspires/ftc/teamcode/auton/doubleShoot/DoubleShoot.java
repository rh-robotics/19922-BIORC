package org.firstinspires.ftc.teamcode.auton.doubleShoot;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.auton.StartConfig;
import org.firstinspires.ftc.teamcode.auton.doubleShoot.blue.BlueAudiencePaths;
import org.firstinspires.ftc.teamcode.auton.doubleShoot.blue.BlueScreenPaths;
import org.firstinspires.ftc.teamcode.auton.doubleShoot.red.RedAudiencePaths;
import org.firstinspires.ftc.teamcode.auton.doubleShoot.red.RedScreenPaths;
import org.firstinspires.ftc.teamcode.subsystems.Robot;
import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class DoubleShoot {
    Robot robot;
    StartConfig startConfig;
    Follower follower;
    public DoubleShoot(Robot robot, Follower follower) {
        this.robot = robot;
        this.follower = follower;
    }

    public void setStartConfig(StartConfig startConfig) {
        this.startConfig = startConfig;
    }

    // Main Run Function
    public void run() {
        switch (startConfig) {
            case RED_AUDIENCE:      redAudience(); break;
            case RED_SCREEN:        redScreen(); break;
            case BLUE_AUDIENCE:     blueAudience(); break;
            case BLUE_SCREEN:       blueScreen(); break;
            default: break;
        }
    }

    // Pathing Methods
    private void redAudience() {
        RedAudiencePaths paths = new RedAudiencePaths();
        follower.setPose(RobotConstants.RED_AUDIENCE_START_POSE);

        schedule(sequential(
                instant(() -> {robot.ramp.rampDown();}),

                follow(follower, paths.path1()),
                instant(() -> {
                    robot.launcher.setLaunching(true);
                    robot.transfer.setRunning(true);
                }),
                waitMs(6000),
                instant(this::stopMechanisms),
                instant(() -> {
                    robot.ramp.rampDown();
                }),

                follow(follower, paths.path2()),
                waitMs(1000),

                follow(follower, paths.path3()),
                instant(() -> {robot.intake.setRunning(true);}),
                waitMs(1000),
                instant(() -> {robot.intake.setRunning(false);}),

                follow(follower, paths.path4()),
                waitMs(1000),
                instant(() -> {
                    robot.ramp.rampUp();
                }),

                follow(follower, paths.path5()),
                instant(() -> {
                    robot.launcher.setLaunching(true);
                    robot.transfer.setRunning(true);
                }),
                waitMs(3000),
                instant(this::stopMechanisms),

                follow(follower, paths.path6())

        ));
    }
    private void redScreen() {
        RedScreenPaths paths = new RedScreenPaths();
        follower.setPose(RobotConstants.RED_SCREEN_START_POSE);

        schedule(sequential(
                instant(() -> {
                    robot.launcher.setLaunching(true);
                }),
                follow(follower, paths.path1()),
                // Stop 1 first shoot

                instant(() -> {
                    robot.transfer.setRunning(true);
                    robot.intake.setRunning(true);
                }),
                waitMs(6000),
                instant(this::stopMechanisms),

                follow(follower, paths.path2()),
                // Stop 2 - flower down
                instant(() -> {
                    robot.ramp.rampDown();
                    robot.intake.setRunning(true);
                }),
                waitMs(1000),


                follow(follower, paths.path3()),
                // Stop 3 intake on at flower
                waitMs(1000),
                instant(() -> {robot.intake.setRunning(false);}),


                follow(follower, paths.path4()),
                // Stop 4 flower up
                waitMs(1000),
                instant(() -> {
                    robot.ramp.rampUp();
                }),

                follow(follower, paths.path5()),
                // Stop 5 second shoot
                instant(() -> {
                    robot.launcher.setLaunching(true);
                    robot.transfer.setRunning(true);
                }),
                waitMs(3000),
                instant(this::stopMechanisms),

                follow(follower, paths.path6())
        ));
    }
    private void blueAudience() {
        BlueAudiencePaths paths = new BlueAudiencePaths();
        follower.setPose(RobotConstants.BLUE_AUDIENCE_START_POSE);

        schedule(sequential(
                follow(follower, paths.path1()) ,
                follow(follower, paths.path2()),
                follow(follower, paths.path3()),
                follow(follower, paths.path4()),
                follow(follower, paths.path5())
        ));
    }
    private void blueScreen() {
        BlueScreenPaths paths = new BlueScreenPaths();
        follower.setPose(RobotConstants.BLUE_SCREEN_START_POSE);

        schedule(sequential(
                follow(follower, paths.path1()) ,
                follow(follower, paths.path2()),
                follow(follower, paths.path3()),
                follow(follower, paths.path4()),
                follow(follower, paths.path5())
        ));
    }

    private void stopMechanisms() {
        robot.launcher.setLaunching(false);
        robot.intake.setRunning(false);
        robot.transfer.setRunning(false);
    }
}
