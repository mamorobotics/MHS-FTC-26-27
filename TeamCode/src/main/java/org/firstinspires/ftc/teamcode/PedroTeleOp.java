package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "PedroTeleOp")
public class PedroTeleOp extends OpMode {

    private Follower follower;
    private Servo shooterAdjustL;
    private Servo shooterAdjustR;
    private double L;
    private double R;
    private boolean lastA = false;
    private boolean grabberToggle;
    private DcMotorEx intake = null;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        intake  = hardwareMap.get(DcMotorEx.class, "intake");

        shooterAdjustL = hardwareMap.get(Servo.class, "shooterAdjustL");
        shooterAdjustR = hardwareMap.get(Servo.class, "shooterAdjustR");

        L = 0.5;
        R = 0.5;
        shooterAdjustL.setPosition(L);
        shooterAdjustR.setPosition(R);
        grabberToggle = false;
    }

    @Override
    public void loop() {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                follower.pose().heading()

        );
        if (gamepad1.right_trigger_pressed)
        {
            intake.setPower(-1.0);
        }
        else if (gamepad1.left_trigger_pressed)
        {
            intake.setPower(1.0);
        }
        else {
            intake.setPower(0.0);
        }
        // Toggle only when A transitions from released to pressed
        if (gamepad1.a && !lastA) {
            grabberToggle = !grabberToggle;

            L = grabberToggle ? 0.66 : 0.33;
            R = 1.0 - L;
        }

        lastA = gamepad1.a;

        ManualDrive.driveOrHold(follower, powers);
        follower.update();

        // Apply shooter adjuster positions
        shooterAdjustL.setPosition(L);
        shooterAdjustR.setPosition(R);

        telemetry.addData("Shooter Toggle", grabberToggle);
        telemetry.addData("Shooter L", shooterAdjustL.getPosition());
        telemetry.addData("Shooter R", shooterAdjustR.getPosition());

        Pose robotPose = follower.pose(); // returns a Pose object
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading",
                Math.toDegrees(robotPose.heading()));

        telemetry.addData("Follower Mode", follower.mode());
        telemetry.addData("Holding", follower.holding());
        telemetry.addData("Manual", follower.manual());

        telemetry.addData("Velocity X", follower.velocity().vx);
        telemetry.addData("Velocity Y", follower.velocity().vy);
        telemetry.addData("Angular Velocity", follower.velocity().omega);

        telemetry.update();
    }
}