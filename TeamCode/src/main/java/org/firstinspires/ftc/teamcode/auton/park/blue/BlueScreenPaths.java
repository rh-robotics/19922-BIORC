package org.firstinspires.ftc.teamcode.auton.park.blue;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class BlueScreenPaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(132.7, 110.1, 180);
    private final Pose path1 = poseFactory.of(112.5141, 80.5608, 90);
    private final Pose path1Control1 = poseFactory.of(114.3932, 98.519, 0);
    private final Pose point2Start = poseFactory.of(112.5141, 80.5608, 90);
    private final Pose point2 = poseFactory.of(93.1939, 23.9888, 0);
    private final Pose point2Control1 = poseFactory.of(116.9399, 42.7475, 0);
    private final Pose point3 = poseFactory.of(127.2054, 23.2559, 0);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }
}
