package org.firstinspires.ftc.teamcode.subsystems;

public class RobotConstants {
    // drive train constants
    public static boolean usingSwerve = false;
    public static boolean usingEncoders = false;
    public static String[] driveMotors = new String[] {"leftFront", "rightFront", "leftRear", "rightRear"};
    public static boolean[] driveMotorDirections = new boolean[] {false, false, false, false}; // is reversed


    // launcher constants
    public static double[] ballSizePositions = new double[] {0.65};
    public static double[] launcherSpeeds = new double[] {0.0, 0.3, 0.5, 0.7, 0.8, 0.9, 1.0};
    public static double[] hoodPositions = new double[] {0.45, 0.40, 0.35, 0.30, 0.25, 0.20, 0.15, 0.10};
    public static double[] kickerPositions = new double[] {1.0, 0.67}; // down, up
}
