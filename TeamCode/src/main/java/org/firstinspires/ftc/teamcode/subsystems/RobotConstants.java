package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class RobotConstants {
    // drive train constants
    public static boolean usingSwerve = false; // TODO: MUST UPDATE PEDRO CONSTANTS AS WELL TO CHANGE THIS
    public static boolean usingFieldCentric = true;
    public static boolean usingEncoders = false;
    public static String[] driveMotors = new String[] {"leftFront", "rightFront", "leftRear", "rightRear"};
    public static boolean[] driveMotorDirections = new boolean[] {true, false, true, false}; // is reversed
    public static boolean ANDREW_DRIVING = true;

    // launcher constants
    public static double[] ballSizePositions = new double[] {0.22};
    public static double selectorLockedPosition = 0.35;
    public static double[] launcherSpeeds = new double[] {0.0, 0.3, 0.4, 0.45, 0.5, 0.55, 0.6, 0.7, 0.8, 0.9, 1.0};
    public static double[] hoodPositions = new double[] {0.85, 0.80, 0.75, 0.70, 0.65, 0.60, 0.55};

    // pose
    private static final PoseFactory p = PoseFactory.degrees();
    public static Pose TESTING_START_POSE = p.of(0,0,0);

    // transfer
    public static double jerkBackTime = 0.2;
}
