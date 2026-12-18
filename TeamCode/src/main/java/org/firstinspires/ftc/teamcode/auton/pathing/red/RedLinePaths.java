package org.firstinspires.ftc.teamcode.auton.pathing.red;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.auton.pathing.PathLibrary;
import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class RedLinePaths implements PathLibrary {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = RobotConstants.RED_LINE_START_POSE;
    private final Pose path1 = poseFactory.of(59.0041, 22.8574, 90);
    private final Pose point2 = poseFactory.of(22.9191, 46.6405, 172.8942);
    private final Pose point2Control1 = poseFactory.of(39.8662, 44.5279, 0);
    private final Pose point3Start = poseFactory.of(22.9191, 46.6405, 180);
    private final Pose point3 = poseFactory.of(10.8528, 46.6576, 180);
    private final Pose point4Start = poseFactory.of(10.8528, 46.6576, 180);
    private final Pose point4 = poseFactory.of(58.5971, 118.2948, 270);
    private final Pose point4Control1 = poseFactory.of(18.8072, 104.6771, 0);
    private final Pose point5 = poseFactory.of(9.4693, 116.7514, -178.2005);

    public Path[] paths = new Path[] {path1(), path2(), path3(), path4(), path5()};

    public Path path1() {
        return line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return curve(path1, point2Control1, point2).tangent();
    }

    public Path path3() {
        return line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return line(point4, point5).tangent();
    }

    public Path[] getPaths() {
        return paths;
    }
}
