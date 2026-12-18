package org.firstinspires.ftc.teamcode.subsystems.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.subsystems.GameConstants;
import org.firstinspires.ftc.teamcode.subsystems.RobotConstants;

public class Constants {

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set(RobotConstants.driveMotors[0]);
        c.frontRightName.set(RobotConstants.driveMotors[1]);
        c.backLeftName.set(RobotConstants.driveMotors[2]);
        c.backRightName.set(RobotConstants.driveMotors[3]);
        c.frontLeftDirection.set(RobotConstants.driveMotorDirections[0] ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(RobotConstants.driveMotorDirections[1] ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(RobotConstants.driveMotorDirections[2] ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(RobotConstants.driveMotorDirections[3] ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);

        c.manualBrakeMode.set(true);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set((2.8952050396776574-2.4404498723548227-2.454794185368095)/3);
        c.yPodOffset.set((6.624355766716905-6.583473025344488-6.782897588774914)/3);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.38286248555122704);
                Controller secondaryTranslationalForward = Controller.proportional(0.1414574581371508);
                Controller primaryTranslationalLateral = Controller.proportional(0.8967931202602802);
                Controller secondaryTranslationalLateral = Controller.proportional(0.3313410951826718);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.014731962467125515));
                c.brake.set(Controller.proportionalFeedforward(0.012522168097056688));

                c.headingFeedback.set(Controller.proportional(7.063776061221185));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.058785982296569395, 0.00382588462303637));

                c.linearBrakeCoefficients.set(Matrix.diag(0.1257956136999848, 0.07792347223656822));
                c.quadraticBrakeCoefficients.set(Matrix.diag(6.493066469001365E-4, 0.0014294185388209393));

                c.maxAchievableForwardVelocity.set(74.31933032443104);
                c.maxAchievableStrafeVelocity.set(56.804478538392615);
                c.naturalForwardDeceleration.set(31.47459942107386);
                c.naturalStrafeDeceleration.set(63.87658326634355);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}