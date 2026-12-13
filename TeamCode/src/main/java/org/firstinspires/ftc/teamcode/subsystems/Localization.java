//package org.firstinspires.ftc.teamcode.subsystems;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.math.Pose;
//import com.pedropathing.math.Vector;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
//import org.firstinspires.ftc.teamcode.subsystems.pedro.Constants;
//import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
//import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;
//
//public class Localization {
//    private Follower robotPose;
//    private Follower movementTracker;
//
//    public Localization(HardwareMap hardwareMap) {
//        robotPose = Constants.create(hardwareMap);
//        movementTracker = Constants.create(hardwareMap);
//    }
//
//    public Pose getPose() {
//        return robotPose.pose();
//    }
//
//    public void updatePoseFromAprilTag(AprilTagClusterDetection cluster) {
//        Pose3D pose = cluster.robotPose;
//        robotPose.setPose(new Pose(pose.getPosition().x, pose.getPosition().y, pose.getOrientation().getYaw(AngleUnit.DEGREES)));
//    }
//
//    public Pose getMovementTrackerPose() {
//        return movementTracker.pose();
//    }
//
//    public void resetMovementTracker() {
//        movementTracker.setPose(new Pose(0,0,0));
//    }
//}