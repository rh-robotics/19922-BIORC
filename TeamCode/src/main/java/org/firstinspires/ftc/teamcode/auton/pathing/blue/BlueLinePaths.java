package org.firstinspires.ftc.teamcode.auton.pathing.blue;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.auton.pathing.PathLibrary;
import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class BlueLinePaths implements PathLibrary {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = RobotConstants.BLUE_LINE_START_POSE;
    private final Pose path1 = poseFactory.of(58.6998, 22.2927, 90);
    private final Pose path1Control1 = poseFactory.of(15.9857, 38.6896, 0);
    private final Pose point2Start = poseFactory.of(58.6998, 22.2927, 90);
    private final Pose point2 = poseFactory.of(19.6089, 46.8011, 180);
    private final Pose point3 = poseFactory.of(11.148, 46.8628, 179.582);
    private final Pose point4Start = poseFactory.of(11.148, 46.8628, 180);
    private final Pose point4 = poseFactory.of(58.6009, 119.1746, 270);
    private final Pose point4Control1 = poseFactory.of(19.0078, 118.4763, 0);
    private final Pose point5Start = poseFactory.of(58.6009, 119.1746, 270);
    private final Pose point5 = poseFactory.of(9.5875, 111.0682, 180);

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
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path[] getPaths() {
        return paths;
    }
}
