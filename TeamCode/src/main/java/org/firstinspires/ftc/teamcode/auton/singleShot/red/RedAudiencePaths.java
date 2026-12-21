package org.firstinspires.ftc.teamcode.auton.singleShot.red;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class RedAudiencePaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(8.0696, 31.079, 180);
    private final Pose path1 = poseFactory.of(57.8429, 8.0831, 90);
    private final Pose path1Control1 = poseFactory.of(40.9738, 16.2271, 0);
    private final Pose point2Start = poseFactory.of(57.8429, 8.0831, 90);
    private final Pose point2 = poseFactory.of(57.3955, 119.1581, 0);
    private final Pose point2Control1 = poseFactory.of(73.6405, 63.2593, 0);
    private final Pose point3 = poseFactory.of(12.7047, 119.8782, 0);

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
