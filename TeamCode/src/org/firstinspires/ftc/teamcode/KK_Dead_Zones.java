package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp

public class KK_Dead_Zones extends LinearOpMode {

    @Override

    public void runOpMode(){

        double stick = 0.01;
        double deadZone = 0.05;
        double power = stick;

        if (Math.abs(stick) < deadZone){

            power = 0;

        }

        telemetry.addData("Stick", stick);
        telemetry.addData("Power", power);
        telemetry.update();

        waitForStart();

    }
}
