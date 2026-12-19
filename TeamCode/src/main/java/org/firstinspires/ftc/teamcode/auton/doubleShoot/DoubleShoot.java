package org.firstinspires.ftc.teamcode.auton.doubleShoot;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;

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
    public void runDoubleShoot() {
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
                follow(follower, paths.path1()) ,
                follow(follower, paths.path2()),
                follow(follower, paths.path3()),
                follow(follower, paths.path4()),
                follow(follower, paths.path5())
        ));
    }
    private void redScreen() {
        RedScreenPaths paths = new RedScreenPaths();
        follower.setPose(RobotConstants.RED_SCREEN_START_POSE);

        schedule(sequential(
                follow(follower, paths.path1()) ,
                follow(follower, paths.path2()),
                follow(follower, paths.path3()),
                follow(follower, paths.path4()),
                follow(follower, paths.path5())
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
}
