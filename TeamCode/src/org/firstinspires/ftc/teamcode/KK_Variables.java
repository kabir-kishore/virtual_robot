package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class KK_Variables extends LinearOpMode {

    @Override

    public void runOpMode() {

        int pollen = 3;
        double motorSpeed = 0.61;
        boolean clawOpen = true;
        String winner = "MAVERICKS!!! :)";

        telemetry.addData("Pollen", pollen);
        telemetry.addData("Motor Speed", motorSpeed);
        telemetry.addData("Claw Open", clawOpen);
        telemetry.addData("Winner", winner);
        telemetry.update();

        waitForStart();



    }

}
