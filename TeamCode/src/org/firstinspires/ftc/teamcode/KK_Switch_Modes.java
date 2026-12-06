package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp

public class KK_Switch_Modes extends LinearOpMode {

    @Override
    public void runOpMode() {

        String modes = "slow";
        double maxSpeed = 0.6;

        switch(modes){

            case "SLOW":

                maxSpeed = 0.3;

                break;

            case "TURBO":

                maxSpeed = 1.0;

                break;


        }

        telemetry.addData("Mode", modes);
        telemetry.addData("Maximum Power", maxSpeed);
        telemetry.update();

        waitForStart();

    }
}
