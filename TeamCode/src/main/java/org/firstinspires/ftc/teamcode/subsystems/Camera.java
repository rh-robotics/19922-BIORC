package org.firstinspires.ftc.teamcode.subsystems;

import android.sax.StartElementListener;
import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.reference.AprilTagWebcam;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.ArrayList;
import java.util.List;

public class Camera {
    VisionPortal visionPortal;
    private List<AprilTagDetection> detectedTags = new ArrayList<>();
    AprilTagWebcam aprilTagWebcam = new AprilTagWebcam();
    Hive activeHive;

    public Camera(HardwareMap hardwareMap, Telemetry telemetry) {
        aprilTagWebcam.init(hardwareMap, telemetry);
    }

    // returns true if it can see at least one hive in list
    public boolean canSeeHive(Hive[] hives) {
        AprilTagClusterDetection detectedCluster = getAprilTagClusters(hives);

        if (detectedCluster != null) {
            activeHive = nameToHive(detectedCluster.metadata.name);
            return true;
        }

        return false;
    }

    public double[] getVectorToAprilTag(AprilTagClusterDetection cluster) {
        AprilTagPoseFtc clusterPose = cluster.ftcPose;
        return new double[] {clusterPose.x, clusterPose.y};
    }

    public AprilTagClusterDetection getAprilTagClusters(Hive[] hives) {
        aprilTagWebcam.update();

        for (AprilTagDetection detection : aprilTagWebcam.getDetectedTags()) {
            if (detection instanceof AprilTagClusterDetection) {
                AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;

                if (cluster.metadata != null) {
                    for (Hive hive : hives) {
                        if (cluster.metadata.name.equals(hiveToName(hive))) {
                            return cluster;
                        }
                    }
                }
            }
        }

        return null;
    }

    public List<AprilTagDetection> getDetections() {
        aprilTagWebcam.update();

        return aprilTagWebcam.getDetectedTags();
    }

    private Hive nameToHive(String name) {
        switch (name) {
            case "RED AUDIENCE":
                return Hive.RED_AUDIENCE;
            case "RED SCORING":
                return Hive.RED_SCORING;
            case "BLUE AUDIENCE":
                return Hive.BLUE_AUDIENCE;
            case "BLUE SCORING":
                return Hive.BLUE_SCORING;
        }
        return null;
    }

    private String hiveToName(Hive hive) {
        switch (hive) {
            case RED_AUDIENCE:
                return "RED AUDIENCE";
            case RED_SCORING:
                return "RED SCORING";
            case BLUE_AUDIENCE:
                return "BLUE AUDIENCE";
            case BLUE_SCORING:
                return "BLUE SCORING";
        }
        return null;
    }
}
