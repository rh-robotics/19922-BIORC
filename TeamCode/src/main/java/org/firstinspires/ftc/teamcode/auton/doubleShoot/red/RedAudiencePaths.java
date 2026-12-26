package org.firstinspires.ftc.teamcode.auton.doubleShoot.red;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class RedAudiencePaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(8.0575, 31.0886, 0);
    private final Pose path1 = poseFactory.of(59.2383, 9.6734, 90);
    private final Pose path1Control1 = poseFactory.of(47.1473, 37.8844, 0);
    private final Pose point2Start = poseFactory.of(59.2383, 9.6734, 90);
    private final Pose point2 = poseFactory.of(28.2803, 46.5255, 180);
    private final Pose point2Control1 = poseFactory.of(35.9835, 42.5917, 0);
    private final Pose point3Start = poseFactory.of(28.2803, 46.5255, 180);
    private final Pose point3 = poseFactory.of(12.5134, 46.9339, 180);
    private final Pose point4 = poseFactory.of(27.2406, 47.126, -179.2528);
    private final Pose point5Start = poseFactory.of(27.2406, 47.126, 180);
    private final Pose point5 = poseFactory.of(59.554, 8.0714, 90);
    private final Pose point5Control1 = poseFactory.of(36.4396, 45.1343, 0);
    private final Pose point6Start = poseFactory.of(59.554, 8.0714, 90);
    private final Pose point6 = poseFactory.of(10.2113, 117.4687, 180);
    private final Pose point6Control1 = poseFactory.of(10.9336, 69.0543, 0);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).reverseTangent();
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.curve(point6Start, point6Control1, point6).linear(point6Start, point6);
    }
}