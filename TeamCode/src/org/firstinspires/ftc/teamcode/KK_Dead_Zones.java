package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp

public class KK_Dead_Zones extends LinearOpMode {

    @Override

    public void runOpMode(){
        String modes = "slow";
        double maxSpeed = 0.6;
        double stick = 0.01;
        double deadZone = 0.05;
        double power = stick;

        if (Math.abs(stick) < deadZone){

            power = 0;

        }

        switch(modes){

            case "SLOW":

                maxSpeed = 0.3;

                break;

            case "TURBO":

                maxSpeed = 1.0;

                break;


        }

        telemetry.addData("Stick", stick);
        telemetry.addData("Power", power);
        telemetry.addData("Mode", modes);
        telemetry.addData("Maximum Power", maxSpeed);
        telemetry.update();

        waitForStart();

    }
}
