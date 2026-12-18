package org.firstinspires.ftc.teamcode.auton.pathing.blue;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.auton.pathing.PathLibrary;
import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class BlueBoxPaths implements PathLibrary {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = RobotConstants.BLUE_BOX_START_POSE;
    private final Pose firstShot = poseFactory.of(59.822, 8.2, 90);
    private final Pose firstShotControl1 = poseFactory.of(23.4269, 39.794, 0);
    private final Pose flowerApproachStart = poseFactory.of(59.822, 8.2, 90);
    private final Pose flowerApproach = poseFactory.of(24.8056, 46.3988, 180);
    private final Pose flowerApproachControl1 = poseFactory.of(47.2175, 37.5787, 0);
    private final Pose flowerIntake = poseFactory.of(14.2383, 46.3357, 180);
    private final Pose flowerLeave = poseFactory.of(24.6326, 46.2766, 180);
    private final Pose secondShotStart = poseFactory.of(24.6326, 46.2766, 180);
    private final Pose secondShot = poseFactory.of(60.0508, 8.4054, 90);
    private final Pose box = poseFactory.of(11.4693, 100.782, 90);
    private final Pose boxControl1 = poseFactory.of(16.2703, 40.3542, 0);

    public Path[] paths = new Path[] {path1(), path2(), path3(), path4(), path5(), path6()};

    // Path 1: start box -> first shot (curved, linear turn 0° -> 90°)
    public Path path1() {
        return Paths.curve(start, firstShotControl1, firstShot).linear(start, firstShot);
    }

    // Path 2: first shot -> approach the flower
    public Path path2() {
        return Paths.curve(flowerApproachStart, flowerApproachControl1, flowerApproach).linear(flowerApproachStart, flowerApproach);
    }

    // Path 3: drive into the flower to intake
    public Path path3() {
        return Paths.line(flowerApproach, flowerIntake).constant(flowerIntake);
    }

    // Path 4: back out of the flower
    public Path path4() {
        return Paths.line(flowerIntake, flowerLeave).constant(flowerLeave);
    }

    // Path 5: flower -> second shot
    public Path path5() {
        return Paths.line(secondShotStart, secondShot).linear(secondShotStart, secondShot);
    }

    // Path 6: second shot -> box
    public Path path6() {
        return Paths.curve(secondShot, boxControl1, box).constant(box);
    }

    public Path[] getPaths() {
        return paths;
    }
}