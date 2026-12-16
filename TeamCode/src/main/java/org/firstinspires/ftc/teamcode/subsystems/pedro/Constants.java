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
        c.xPodOffset.set(-2.1500953914612295);
        c.yPodOffset.set(-6.255359199103409);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.36918662234566946);
                Controller secondaryTranslationalForward = Controller.proportional(0.1364045921084923);
                Controller primaryTranslationalLateral = Controller.proportional(0.5309687870520178);
                Controller secondaryTranslationalLateral = Controller.proportional(0.19617877906843104);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013425199223884438));
                c.brake.set(Controller.proportionalFeedforward(0.011411419340301772));

                c.headingFeedback.set(Controller.proportional(6.25659882191807));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06024132925196934, 0.003176912001961228));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11320304273008826, 0.07051242647806064));
                c.quadraticBrakeCoefficients.set(Matrix.diag(8.922103422386485E-4, 0.0012740925207237257));

                c.maxAchievableForwardVelocity.set(73.19202434703944);
                c.maxAchievableStrafeVelocity.set(61.05489159292517);
                c.naturalForwardDeceleration.set(35.42886032856661);
                c.naturalStrafeDeceleration.set(68.76557993910151);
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