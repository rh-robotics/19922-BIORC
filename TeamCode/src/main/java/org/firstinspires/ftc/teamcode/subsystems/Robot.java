package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.drivetrain.DriveTrain;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;

public class Robot {
    public GameConstants gameConstants;
    public Intake intake;
    public Launcher launcher;
    public Transfer transfer;
//    private Turret turret;
    public DriveTrain drive;
    public Camera camera;
    public Ramp ramp;

    public Robot(HardwareMap hardwareMap, Telemetry telemetry, Alliance alliance) {
        intake = new Intake(hardwareMap);
        launcher = new Launcher(hardwareMap);
        transfer = new Transfer(hardwareMap);
        camera = new Camera(hardwareMap, telemetry);
        drive = new DriveTrain(hardwareMap, RobotConstants.TESTING_START_POSE);
        ramp = new Ramp(hardwareMap);

        gameConstants = new GameConstants(alliance);
    }

    public Robot(HardwareMap hardwareMap, Telemetry telemetry) { // Init of Robot w/o Alliance
        intake = new Intake(hardwareMap);
        launcher = new Launcher(hardwareMap);
        transfer = new Transfer(hardwareMap);
        camera = new Camera(hardwareMap, telemetry);
        drive = new DriveTrain(hardwareMap, RobotConstants.TESTING_START_POSE);
        ramp = new Ramp(hardwareMap);
    }

    public void setAlliance(Alliance alliance) {
        gameConstants = new GameConstants(alliance);
    }

    public void loop(Gamepad gamepad, Telemetry telemetry) {
        // set drive
        double forward, strafe, turn;

        if (RobotConstants.ANDREW_DRIVING) {
            forward = gamepad.right_stick_y;
            strafe = gamepad.right_stick_x;
            turn = gamepad.left_stick_x;
        } else {
            forward = gamepad.left_stick_y;
            strafe = gamepad.left_stick_x;
            turn = gamepad.right_stick_x*-1;
        }

        drive.updateTeleop(forward, strafe, turn);

        if (gamepad.right_stick_button && gamepad.left_stick_button) {
            drive.resetHeading(0);
        }

        // set intake
        boolean rejecting = gamepad.dpad_up;
        intake.changeIntakeState(gamepad.crossWasPressed());
        intake.setReject(rejecting); // reject takes priority

        if (gamepad.crossWasPressed() && !intake.isRunning()) { // jerk back at end of intaking
            transfer.jerkBackThenPause(0.0001, 6); // let the launcher speed up before shooting

            // TODO: go past launching position to let balls drop through
        }

        // set launcher
        boolean launching = launcher.getLaunching();
        if (gamepad.circle && !launching) {
            transfer.jerkBackThenPause(0.0001, 6); // let the launcher speed up before shooting
            launcher.setLaunching(true);
        } else if ((gamepad.square && launching) || intake.isRunning()) { // not launching takes priority
            launcher.setLaunching(false);
        }

        launcher.setRejecting(intake.isRunning());

        // adjust launch speed
        if (gamepad.rightBumperWasPressed()) { launcher.increaseLaunchingPower();}
        if (gamepad.leftBumperWasPressed()) { launcher.decreaseLaunchingPower();}

        // adjust hood pos
        launcher.changeHoodPos((gamepad.dpad_right ? 1 : 0) - (gamepad.dpad_left ? 1 : 0));
        launcher.updateLauncher();

        // set transfer
        transfer.setRunning((intake.isRunning() && !rejecting) || launching); // if launching or intaking, run transfer. transfer never runs backward, but this can be changed. wasn't sure.

        // set ramp
        if (gamepad.dpad_down) {
            ramp.rampDown();
        } else {
            ramp.rampUp();
        }
    }

    public void printGameControls(Telemetry telemetry) {
        telemetry.addLine("Drive: ");

        if (RobotConstants.ANDREW_DRIVING) {
            telemetry.addLine("     Right Joystick Y: Forward/Back");
            telemetry.addLine("     Right Joystick X: Strafe");
            telemetry.addLine("     Left Joystick X: Turn");
        } else {
            telemetry.addLine("     Left Joystick Y: Forward/Back");
            telemetry.addLine("     Left Joystick X: Strafe");
            telemetry.addLine("     Right Joystick X: Turn");
        }

        telemetry.addLine("     Both Joysticks Down: Reset Heading");
        telemetry.addLine("     Auto-Aim (if applicable): D-Pad Up");

        telemetry.addLine("");
        telemetry.addLine("Launch: ");
        telemetry.addLine("     Launcher On: Circle");
        telemetry.addLine("     Launcher Off: Square");
        telemetry.addLine("     Change Hood Pos: D-Pad L/R");
        telemetry.addLine("     Change Launcher Speed: Bumpers");
        telemetry.addLine("");
        telemetry.addLine("Intake: ");
        telemetry.addLine("     Intake: Cross");
        telemetry.addLine("     Reject: D-Pad Up");
        telemetry.addLine("");
        telemetry.addLine("Ramp: ");
        telemetry.addLine("     Down: D-Pad Down");
        telemetry.addLine("");
        telemetry.addLine("Transfer runs whenever intake or launcher runs.");
        telemetry.addLine("");
        telemetry.addLine("");

        telemetry.addLine("Launch Data");
        telemetry.addData("Launcher Power", launcher.getLaunchPower());
        telemetry.addData("Launcher Velocity", launcher.getLaunchVelocity());
        telemetry.addLine("");
        telemetry.addLine("Intake Data");
        telemetry.addData("Is running", intake.running);
        telemetry.addData("Intake Velocity", intake.getVelocity());
    }


    // put testing things in here, just to keep things organized
    public void test(Gamepad gamepad, Telemetry telemetry) {
        if (gamepad.start && camera.canSeeHive(gameConstants.scorableHives) && drive.getMode() != Follower.Mode.FOLLOW) {
            drive.autoAim(camera.getAprilTagClusters(gameConstants.scorableHives));
        }

        if (gamepad.back) {
            drive.turnTo(0);
        }

        if (gamepad.triangle) {
            drive.turn(90);
        }

        if (gamepad.circle) {
            launcher.setSelector(0.0);
        }

        printTesting(telemetry);
    }

    // put testing things in here, just to keep things organized
    public void printTesting(Telemetry telemetry) {
        telemetry.addLine("Controls");
        telemetry.addData("Zero Selector", "Circle");
        telemetry.addData("Start & can see", "auto aim");
        telemetry.addData("Back", "turn to 0");
        telemetry.addData("Triangle", "turn 90");
        telemetry.addLine("");

        telemetry.addData("Launching", launcher.getLaunching());
        telemetry.addData("Drive mode", drive.getMode());
        telemetry.addData("Scorable hives", gameConstants.scorableHives[0].name());
        telemetry.addLine("");

        AprilTagClusterDetection detectedCluster = camera.getAprilTagClusters(gameConstants.scorableHives);
        if (detectedCluster != null) {
            telemetry.addData("Can see (of scorable)", detectedCluster.metadata.name);
            telemetry.addData("Distance to AprilTag", camera.distanceToHive(detectedCluster));
            telemetry.addData("Bearing to AprilTag", camera.angleToHive(detectedCluster));
            telemetry.addData("Z to AprilTag", detectedCluster.rawPose.z);
        }
    }
}
