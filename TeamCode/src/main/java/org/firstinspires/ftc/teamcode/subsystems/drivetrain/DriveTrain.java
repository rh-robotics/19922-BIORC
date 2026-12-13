package org.firstinspires.ftc.teamcode.subsystems.drivetrain;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class DriveTrain {
    private DrivePod[] pods;
    private HardwareMap hardwareMap;
    public DriveTrain(HardwareMap hardwareMap) {
        this.hardwareMap = hardwareMap;
        if (!RobotConstants.usingSwerve) {
            pods =  new DrivePod[] {
                    getStrafePod(0),
                    getStrafePod(1),
                    getStrafePod(2),
                    getStrafePod(3)
            };
        }
    }

    public void setStrafeDrive(double forward, double strafe, double turn) {
        setPodPower(0, forward + strafe + turn);
        setPodPower(1, forward - strafe + turn);
        setPodPower(2, forward - strafe - turn);
        setPodPower(3, forward + strafe - turn);
    }

    private void setPodPower(int i, double power) {
        pods[i].setPower(power);
    }

    public double getPodPower(int i) {
        return pods[i].getPower();
    }

    public StrafePod getStrafePod(int i) {
        return new StrafePod(hardwareMap, RobotConstants.driveMotors[0], RobotConstants.driveMotorDirections[0]);
    }
}
