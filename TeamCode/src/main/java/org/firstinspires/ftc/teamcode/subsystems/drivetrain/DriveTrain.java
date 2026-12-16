package org.firstinspires.ftc.teamcode.subsystems.drivetrain;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;
import org.firstinspires.ftc.teamcode.subsystems.pedro.Constants;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;

public class DriveTrain {
    private DrivePod[] pods;
    private Follower follower;
    private Follower movementTracker; // resets to (0,0,0), accumulates changes in pose
    private Pose startPose;

    private final PoseFactory p = PoseFactory.degrees();

    public DriveTrain(HardwareMap hardwareMap, Pose startPose) {
        this.startPose = startPose;

        follower = Constants.create(hardwareMap);
        movementTracker = Constants.create(hardwareMap);

        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
    }

    public void update() {
        follower.update();
        Scheduler.execute();
    }

    public void updateTeleop(double forward, double lateral, double turn) {
        follower.manual(forward, lateral, turn);
        update();
    }

    public void autoAim(AprilTagClusterDetection cluster) {
        turn(cluster.ftcPose.yaw);
    }

    // clockwise
    public void turn(double degrees) {
        Pose base = p.of(0, 0, 0);
        Pose turned = p.of(0, 0, degrees);

        schedule(follow(follower, line(base, turned).linear(base, turned)));
    }

    public Pose getPose() {
        return follower.pose();
    }

    public void updatePoseFromAprilTag(AprilTagClusterDetection cluster) {
        Pose3D pose = cluster.robotPose;
        follower.setPose(new Pose(pose.getPosition().x, pose.getPosition().y, pose.getOrientation().getYaw(AngleUnit.DEGREES)));
    }

    public Pose getMovementTrackerPose() {
        return movementTracker.pose();
    }

    public void resetMovementTracker() {
        movementTracker.setPose(new Pose(0,0,0));
    }

    public Follower.Mode getMode() {
        return follower.mode();
    }
}
