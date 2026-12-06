package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "PedroTeleOp")
public class PedroTeleOp extends OpMode {

    private Follower follower;

    private DcMotorEx intake = null;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        intake  = hardwareMap.get(DcMotorEx.class, "intake");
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


        ManualDrive.driveOrHold(follower, powers);
        follower.update();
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