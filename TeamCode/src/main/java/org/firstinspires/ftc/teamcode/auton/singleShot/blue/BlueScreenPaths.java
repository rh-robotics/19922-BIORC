package org.firstinspires.ftc.teamcode.auton.singleShot.blue;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class BlueScreenPaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(132.7, 110.1, 180);
    private final Pose path1 = poseFactory.of(83.8861, 132.4052, 270);
    private final Pose path1Control1 = poseFactory.of(112.2757, 102.9425, 0);
    private final Pose point2Start = poseFactory.of(83.8861, 132.4052, 270);
    private final Pose point2 = poseFactory.of(119.9216, 77.1343, 225);
    private final Pose point2Control1 = poseFactory.of(115.8424, 90.4312, 0);
    private final Pose point3Start = poseFactory.of(119.9216, 77.1343, 225);
    private final Pose point3 = poseFactory.of(95.1776, 23.6808, 180);
    private final Pose point3Control1 = poseFactory.of(118.6492, 47.3841, 0);
    private final Pose point4 = poseFactory.of(128.3528, 22.6574, 178.233);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).reverseTangent();
    }

}
