package org.firstinspires.ftc.teamcode.subsystems;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class RobotConstants {
    // drive train constants
    public static boolean usingSwerve = false; // TODO: MUST UPDATE PEDRO CONSTANTS AS WELL TO CHANGE THIS
    public static boolean usingFieldCentric = true;
    public static boolean usingEncoders = false; // NOT IN USE
    public static String[] driveMotors = new String[] {"leftFront", "rightFront", "leftRear", "rightRear"};
    public static boolean[] driveMotorDirections = new boolean[] {false, true, false, true}; // is reversed
    public static boolean ANDREW_DRIVING = false;

    // launcher constants
    public static boolean lockLauncher = true;
    public static double[] ballSizePositions = new double[] {0.35};
    public static double selectorLockedPosition = 0.71; // just redundancy to make sure that if we accidentally set it to this it doesn't change
    public static double[] launcherSpeeds = new double[] {0.0, 0.53};
    public static double[] hoodPositions = new double[] {0.85, 0.899, 0.75, 0.70, 0.65, 0.60, 0.55};

    // ramp
    public static double rampUpPosition = 1.0;
    public static double rampDownPosition = 0.33;

    // start poses
    static PoseFactory poseFactory = PoseFactory.degrees();
    public static Pose TESTING_START_POSE = poseFactory.of(0, 0, 0);
    public static Pose RED_SCREEN_START_POSE = poseFactory.of(9.5983, 81.1582, 0);
    public static Pose RED_AUDIENCE_START_POSE = poseFactory.of(6.7348, 22.6778, 0);
    public static Pose BLUE_AUDIENCE_START_POSE = poseFactory.of(133.3533, 57.5496, 180);
    public static Pose BLUE_SCREEN_START_POSE = poseFactory.of(9.5983, 81.1582, 0);
}
