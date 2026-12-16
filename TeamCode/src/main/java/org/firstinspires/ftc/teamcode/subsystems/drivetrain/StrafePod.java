package org.firstinspires.ftc.teamcode.subsystems.drivetrain;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;
import org.firstinspires.ftc.teamcode.subsystems.lights.Direction;

// Not really used right now
public class StrafePod implements DrivePod {
    DcMotor pod;
    public StrafePod(HardwareMap hardwareMap, String name, boolean reversed) {
        pod = hardwareMap.get(DcMotor.class, name);

        if (reversed) {
            pod.setDirection(DcMotorSimple.Direction.REVERSE);
        } else {
            pod.setDirection(DcMotorSimple.Direction.FORWARD);
        }

        if (RobotConstants.usingEncoders) {
            pod.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        } else {
            pod.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
    }

    @Override
    public void setPower(double power) {
        pod.setPower(power);
    }

    @Override
    public double getPower() {
        return pod.getPower();
    }
}
