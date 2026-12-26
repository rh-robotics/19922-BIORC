package org.firstinspires.ftc.teamcode.auton.park.red;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class RedAudiencePaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(8.0575, 31.0886, 0);
    private final Pose path1 = poseFactory.of(31.4163, 86.5929, 90);
    private final Pose path1Control1 = poseFactory.of(25.7105, 39.5969, 0);
    private final Pose point2Start = poseFactory.of(31.4163, 86.5929, 90);
    private final Pose point2 = poseFactory.of(41.6913, 118.2188, 180);
    private final Pose point2Control1 = poseFactory.of(36.1824, 110.6803, 0);
    private final Pose point3 = poseFactory.of(14.3233, 121.1464, 180);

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
