
package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.AutoPaths;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "PedroAutoDeluxe", group = "Autonomous")
public class PedroAutoDeluxe extends LinearOpMode {

    private Follower follower;

    private final AutoPaths paths = new AutoPaths();

    // ==========================================
    // AUTONOMOUS ROUTINE
    // ==========================================

    public Command autoRoutine() {

        return sequential(

                // List paths in the order they should execute

                follow(follower, paths.startToScore()),
                follow(follower, paths.scoreToFlower())

        );
    }


    // ==========================================
    // RUN OPMODE
    // ==========================================

    @Override
    public void runOpMode() {

        Scheduler.reset();

        follower = Constants.create(hardwareMap);

        follower.setPose(paths.startPose);
        follower.update();

        telemetry.addLine("Pedro Autonomous Ready");
        telemetry.update();

        waitForStart();

        if (isStopRequested()) return;

        schedule(autoRoutine());

        while (opModeIsActive()) {

            follower.update();
            Scheduler.execute();

            telemetry.addData("X", follower.pose().x());
            telemetry.addData("Y", follower.pose().y());
            telemetry.addData("Heading", follower.pose().heading());

            if (follower.currentPath() != null) {

                telemetry.addData(
                        "Distance Remaining",
                        follower.distanceToEndpoint()
                );

                telemetry.addData(
                        "Path Number",
                        follower.pathIndex()
                );
            }

            telemetry.update();
        }
    }
}
