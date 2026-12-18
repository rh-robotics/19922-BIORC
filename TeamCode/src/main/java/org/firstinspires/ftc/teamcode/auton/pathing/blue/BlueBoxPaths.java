package org.firstinspires.ftc.teamcode.auton.pathing.blue;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class BlueBoxPaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = RobotConstants.BLUE_BOX_START_POSE;
    private final Pose path1 = poseFactory.of(83.8196, 118.4988, 270);
    private final Pose path1Control1 = poseFactory.of(114.2508, 116.0702, 0);
    private final Pose point2Start = poseFactory.of(83.8196, 118.4988, 270);
    private final Pose point2 = poseFactory.of(119.3071, 94.9398, 0);
    private final Pose point3 = poseFactory.of(129.4412, 94.5387, -2.2663);
    private final Pose point4 = poseFactory.of(81.7179, 22.5816, 91.0757);
    private final Pose point4Control1 = poseFactory.of(96.4337, 96.4558, 0);
    private final Pose point4Control2 = poseFactory.of(132.4885, 50.6682, 0);
    private final Pose point4Control3 = poseFactory.of(114.784, 11.3667, 0);
    private final Pose point4Control4 = poseFactory.of(81.2025, 50.034, 0);
    private final Pose point5 = poseFactory.of(131.1334, 27.9656, 6.218);

    public Path[] paths = new Path[] {path1(), path2(), path3(), path4(), path5()};

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).tangent();
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4Control2, point4Control3, point4Control4, point4).reverseTangent();
    }

    public Path path5() {
        return Paths.line(point4, point5).tangent();
    }
}