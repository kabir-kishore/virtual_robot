package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class KK_Squared extends LinearOpMode {

    double count;

    static double square(double x) {

        return x * x;

    }

    @Override
    public void runOpMode() {

        for (count = -1.0; count <= 1.0; count = count + 0.5){

            telemetry.addData("The Square of " + count, square(count));

        }

        telemetry.update();

        waitForStart();

    }
}
