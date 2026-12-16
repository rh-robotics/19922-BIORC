package org.firstinspires.ftc.teamcode.teleop.demonstrationfiles;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@Config
@TeleOp(name="Turret Test")
public class TurretTest extends OpMode {
    DcMotor turret;

    public static int turretPosDeg = 0;
    public static int turretPosEnc = 0;
    public static int turretEncoder = 0;
    public static double turretPower = 0;
    public double TICKS_PER_ROTATION = 1478.675;

    public static double Kp = 0;
    public static double Ki = 0;
    public static double Kd = 0;

    public static double integralSum = 0;

    public static double lastError = 0;
    ElapsedTime timer = new ElapsedTime();

    @Override
    public void init() {
        FtcDashboard dashboard = FtcDashboard.getInstance();
        telemetry = dashboard.getTelemetry();

        turret = hardwareMap.get(DcMotor.class, "turret");

        turret.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    public void loop() {
        turretPosDeg %= 360;
        turretPosEnc = (int) (turretPosDeg * TICKS_PER_ROTATION / 360);

        turret.setPower(getPIDPower());

        telemetry.addData("Turret Power", turret.getPower());
        telemetry.addData("Target Pos (degrees)", turretPosDeg);
        telemetry.addData("Target Pos (encoder ticks)", turretPosEnc);
        telemetry.addData("Turret Target Pos", turret.getTargetPosition());
        telemetry.addData("Turret Current Pos", turret.getCurrentPosition());
        telemetry.update();
    }

    public double getPIDPower() {
        // obtain the encoder position
        int encoderPosition = turret.getCurrentPosition();
        // calculate the error
        int error = turretPosEnc - encoderPosition;

        // rate of change of the error
        double derivative = (error - lastError) / timer.seconds();

        // sum of all error over time
        integralSum = integralSum + (error * timer.seconds());

        lastError = error;

        timer.reset();

        return (Kp * error) + (Ki * integralSum) + (Kd * derivative);
    }
}
