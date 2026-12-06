package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp

public class KK_Classes_And_Objects extends LinearOpMode {

    @Override
    public void runOpMode() {

        Nectar_Color n1 = new Nectar_Color ("Blue");
        Nectar_Color n2 = new Nectar_Color ("Red");

        telemetry.addData("n1", n1.getColor());
        telemetry.addData("n2", n2.getColor());
        telemetry.update();

        waitForStart();

    }

}
