/*
* Instructions for doing autonomous:
* 1. Open the pedroPathing visualizer on a wesbite
* 2. Make sure the starting pose for the bot on the site is the same as the startPose (Seen below)
* 3. Draw out your path. Use control points to make the line curvy and whatnot
* 4. Make sure the bot does not hit anything on the path
* 5. Not super important, but play around the the types of heading pathing like linear, constant, etc.
* 6. Once done, click export, then java
* 7. Copy the poses
* 8. Paste them with all the other poses in AutoPaths.java
* 9. Replace poseFactory with p in the poses
* 10. Copy the path
* 11. Paste the path into the designated paths section in AutoPaths.Java
* 12. Get rid of the first part of the path after "return" (Whatever's red)
* 13. Add the path into this file with all the other followers in their same format
* 14. Upload to bot!
* */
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

                follow(follower, paths.testPath2())


        );
    }


    // ==========================================
    // RUN OPMODE
    // ==========================================

    @Override
    public void runOpMode() {

        Scheduler.reset();

        follower = Constants.create(hardwareMap);

        follower.setPose(paths.startPose);  // Pose reffered to in the instructions. Can be seen in Auto Paths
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
