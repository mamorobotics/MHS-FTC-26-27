package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp (name = "ShooterServo")
public class ShooterServo extends LinearOpMode {
    private Servo shooterTest;

    @Override
    public void runOpMode() {
        shooterTest = hardwareMap.get(Servo.class, "shooterTest");
        shooterTest.setPosition(0.0);
        waitForStart();


        while (opModeIsActive()) {
            if (gamepad1.a)
            {
                shooterTest.setPosition(0.0);
            }
            else if (gamepad1.b)
            {
                shooterTest.setPosition(1.0);
            }
            
        }
    }


}
