package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "PedroAuto", group = "Autonomous")
public class PedroAuto extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(24, 24, 90);
    private final Pose starttoscore = poseFactory.of(56.9824, 109.0216, 270);
    private final Pose starttoscoreControl1 = poseFactory.of(0, 138.8631, 0);

    public Path starttoscore() {
        return Paths.curve(start, starttoscoreControl1, starttoscore).linear(start, starttoscore);
    }

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, starttoscore())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());
            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }


}

/* READ!!!!!!!!!
James here. A follower is the basis of PedroPathing. It tells the robot exactly what to do with
* various modes such as:
* FOLLOW: Robot follows designated path
* MANUAL: For TeleOp (Not used here)
* HOLD: Really cool! Makes the robot hold position.
* IDLE: Does nothing, like Harper Morgan.
*
* A Pose is just where the robot is and how it's oriented.
*
* Something of note is that FTC uses a different coordinate system than Pedro.
* FTC's origin is the center of the field, X being the direction parallel to the red alliance wall,
* you can guess what Y is, and Z is vertical. What does that mean? Don't know tbh.
* Pedro uses a more basic coordinate system, having the origin being the bottom left of the field.
*
* How the ivy scheduler works (at least how I think it does) is it gives the advantage by adding
* follower paths multiple times without having each one finish first using the schedule method*/