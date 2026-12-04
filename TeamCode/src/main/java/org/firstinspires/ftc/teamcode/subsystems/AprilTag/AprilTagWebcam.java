package org.firstinspires.ftc.teamcode.subsystems.AprilTag;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.ArrayList;
import java.util.List;

public class AprilTagWebcam {
    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private List<AprilTagDetection> detectedTags = new ArrayList<>();
    private Telemetry telemetry;

    public void init(HardwareMap hwMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        aprilTagProcessor = new AprilTagProcessor.Builder()
                .setTagLibrary(AprilTagGameDatabase.getCurrentGameTagLibrary())
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .setOutputUnits(DistanceUnit.INCH, AngleUnit.DEGREES)
                .build();

        VisionPortal.Builder builder = new VisionPortal.Builder();
        builder.setCamera(hwMap.get(WebcamName.class, "Webcam"));
        builder.setCameraResolution(new Size(640, 480));
        builder.addProcessor(aprilTagProcessor);

        visionPortal = builder.build();
    }

    public void update(){
        detectedTags = aprilTagProcessor.getDetections();
    }

    public List<AprilTagDetection> getDetectedTags() {
        return detectedTags;
    }

    public void displaySingleTagTelemetry(AprilTagSingleDetection detectedId) {
        if (detectedId == null) {
            return;
        }
        if (detectedId.metadata != null) {

                telemetry.addLine(String.format("\n==== (ID %d) %s", detectedId.id, detectedId.metadata.name));
                telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detectedId.ftcPose.x, detectedId.ftcPose.y, detectedId.ftcPose.z));
                telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detectedId.ftcPose.pitch, detectedId.ftcPose.roll, detectedId.ftcPose.yaw));
                telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detectedId.ftcPose.range, detectedId.ftcPose.bearing, detectedId.ftcPose.elevation));
            } else {
                telemetry.addLine(String.format("\n==== (ID %d) Unknown", detectedId.id));
           }


    }

    public void displayClusterTagTelemetry(AprilTagClusterDetection detectedName) {
        if (detectedName == null) {
            return;
        }
        if (detectedName.metadata != null) {

            telemetry.addLine(String.format("\n==== CLUSTER: %s", detectedName.metadata.name));
            telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detectedName.ftcPose.x, detectedName.ftcPose.y, detectedName.ftcPose.z));
            telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detectedName.ftcPose.pitch, detectedName.ftcPose.roll, detectedName.ftcPose.yaw));
            telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detectedName.ftcPose.range, detectedName.ftcPose.bearing, detectedName.ftcPose.elevation));
        } else {
            telemetry.addLine(String.format("\n==== CLUSTER: Unknown"));
        }


    }

//    public AprilTagSingleDetection getTagBySpecificId(int id) {
//        for (AprilTagDetection detection : detectedTags) {
//            if (detection instanceof AprilTagSingleDetection) {
//                AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
//
//                if (single.id == id) {
//                    return single;
//                }
//            }
//        }
//        return null;
//    }

    public AprilTagClusterDetection getAprilTagCluster(String name) {
        for (AprilTagDetection detection : detectedTags) {
            if (detection instanceof AprilTagClusterDetection) {
                AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;

                if (cluster.metadata != null && cluster.metadata.name.equalsIgnoreCase(name)) {
                    if (cluster.ftcPose.z > 37){
                        return cluster;
                    }
                }
            }
        }
        return null;
    }

    public void stop(){
        if (visionPortal != null) {
            visionPortal.close();
        }
    }
}
