package org.firstinspires.ftc.teamcode.teleop.testing;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

@Config
@TeleOp(name="Pinpoint Test", group="testing")
public class PinpointTest extends OpMode {
    GoBildaPinpointDriver pinpoint;

    // Configurable in FTC Dashboard so you can flip directions live without redeploying
    public static String deviceName = "pinpoint";
    public static boolean reverseX = false;
    public static boolean reverseY = false;

    @Override
    public void init() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, deviceName);

        // Change to goBILDA_4_BAR_POD if using 4-bar pods
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);

        updateDirections();
        pinpoint.resetPosAndIMU();
    }

    @Override
    public void loop() {
        updateDirections();

        // Press A on Gamepad 1 to zero out encoders and pose
        if (gamepad1.a) {
            pinpoint.resetPosAndIMU();
        }

        pinpoint.update();

        int xTicks = pinpoint.getEncoderX();
        int yTicks = pinpoint.getEncoderY();
        Pose2D pose = pinpoint.getPosition();

        telemetry.addData("Status", pinpoint.getDeviceStatus());
        telemetry.addData("X Ticks (Forward Pod)", xTicks);
        telemetry.addData("Y Ticks (Strafe Pod)", yTicks);
        telemetry.addData("X Pos (in)", "%.2f", pose.getX(DistanceUnit.INCH));
        telemetry.addData("Y Pos (in)", "%.2f", pose.getY(DistanceUnit.INCH));
        telemetry.addData("Heading (deg)", "%.2f", pose.getHeading(AngleUnit.DEGREES));
        telemetry.update();
    }

    private void updateDirections() {
        pinpoint.setEncoderDirections(
                reverseX ? GoBildaPinpointDriver.EncoderDirection.REVERSED : GoBildaPinpointDriver.EncoderDirection.FORWARD,
                reverseY ? GoBildaPinpointDriver.EncoderDirection.REVERSED : GoBildaPinpointDriver.EncoderDirection.FORWARD
        );
    }
}
