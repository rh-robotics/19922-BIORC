package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;

import java.util.Vector;

public class Camera {

    public boolean canSeeActiveHive() {
        return true;
    }

    public double[] getVectorToAprilTag(AprilTagClusterDetection cluster) {
        AprilTagPoseFtc clusterPose = cluster.ftcPose;
        return new double[] {clusterPose.x, clusterPose.y};
    }
}
