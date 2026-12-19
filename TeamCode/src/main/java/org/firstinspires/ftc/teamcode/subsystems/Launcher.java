package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Launcher {
    private Servo hood, selector;
    private DcMotorEx launch;
    private boolean rejecting = false;

    public double hoodPos = 0;
    public double selectorPos = 0;

    private int launchingPowerIndex = 1;
    private boolean launching = false;

    public Launcher(HardwareMap hardwareMap) {
        launch = hardwareMap.get(DcMotorEx.class, "launcher");
        hood = hardwareMap.get(Servo.class, "launchHood");
        selector = hardwareMap.get(Servo.class, "launchActuator");

        launch.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launch.setDirection(DcMotorSimple.Direction.REVERSE);

        if (RobotConstants.lockLauncher) {
            launch.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        } else {
            launch.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
    }

    public void setLaunchingPower(int sel) {
        launchingPowerIndex = sel;

        updateLauncher();
    }

    public void increaseLaunchingPower() {
        launchingPowerIndex ++;

        if (launchingPowerIndex >= RobotConstants.launcherSpeeds.length) {
            launchingPowerIndex = RobotConstants.launcherSpeeds.length - 1;
        }

        updateLauncher();
    }

    public void decreaseLaunchingPower() {
        launchingPowerIndex --;

        if (launchingPowerIndex < 0) {
            launchingPowerIndex = 0;
        }

        updateLauncher();
    }

    public void setLaunching(boolean launching) {
        this.launching = launching;

        updateLauncher();
    }

    public void updateLauncher() {
        setHood(hoodPos);
        if (launching) {
            launch.setPower(RobotConstants.launcherSpeeds[launchingPowerIndex]);
            setSelector(0);
        } else if (rejecting) {
            launch.setPower(-0.3);
            lockSelector();
        } else {
            launch.setPower(0);
            lockSelector();
        }
    }

    public void setRejecting(boolean rejecting) {
        this.rejecting = rejecting;
    }

    public boolean getReject() {
        return rejecting;
    }

    public void changeHoodPos(int increment) {
        hoodPos += increment;

        if (hoodPos < 0) {
            hoodPos = 0;
        } else if (hoodPos >= RobotConstants.hoodPositions.length) {
            hoodPos = RobotConstants.hoodPositions.length - 1;
        }

        updateLauncher();
    }

    public void lockSelector() {
        selector.setPosition(RobotConstants.selectorLockedPosition);
    }

    public void setHood(int sel) {
        hood.setPosition(.32); //todo this is hardcoded isint that fun!
    }

    public void setHood(double pos) {
        hood.setPosition(.32);//todo this is hardcoded isint that fun!
    }

    public void setSelector(int sel) {
        selector.setPosition(RobotConstants.ballSizePositions[sel]);
    }

    public void setSelector(double pos) {
        selector.setPosition(pos);
    }

    public double getLaunchPower() {
        return RobotConstants.launcherSpeeds[launchingPowerIndex];
    }

    public double getLaunchVelocity() {
        return launch.getVelocity();
    }

    public boolean getLaunching() {
        return launching;
    }

    public double getSelectorPos() {
        return selector.getPosition();
    }

    public double getHoodPos() {
        return hood.getPosition();
    }
}
