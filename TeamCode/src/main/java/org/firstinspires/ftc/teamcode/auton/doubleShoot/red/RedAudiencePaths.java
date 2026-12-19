package org.firstinspires.ftc.teamcode.auton.doubleShoot.red;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class RedAudiencePaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose start = poseFactory.of(6.7348, 22.6778, 0);
    private final Pose path1 = poseFactory.of(59.0041, 22.8574, 90);
    private final Pose point2 = poseFactory.of(22.9191, 46.6405, 172.8942);
    private final Pose point2Control1 = poseFactory.of(39.8662, 44.5279, 0);
    private final Pose point3Start = poseFactory.of(22.9191, 46.6405, 180);
    private final Pose point3 = poseFactory.of(10.8528, 46.6576, 180);
    private final Pose point4Start = poseFactory.of(10.8528, 46.6576, 180);
    private final Pose point4 = poseFactory.of(58.5971, 118.2948, 270);
    private final Pose point4Control1 = poseFactory.of(18.8072, 104.6771, 0);
    private final Pose point5 = poseFactory.of(9.4693, 116.7514, -178.2005);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(path1, point2Control1, point2).tangent();
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point4, point5).tangent();
    }
}