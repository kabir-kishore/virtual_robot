package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp

public class KK_Operators_Better extends LinearOpMode {

    static double applyDeadZone (double stick) {

        if (Math.abs(stick) < 0.05) {

            return 0;

        }
        else {

            return stick;

        }

    }

    static double limit (double stick) {

        if (Math.abs(stick) > 1.0){

            if (stick >= 1.0){

                return 1.0;

            }

            else {

                return -1.0;

            }

        }

        else {

            return stick;

        }

    }

    static String name (double stick){

        if (Math.abs (stick) < 0.05){

            return "Dead " + stick;

        }

        else if (Math.abs (stick) > 1.0){

            return "Clamped " + stick;

        }

        else {

            return "Normal " + stick;

        }


    }

    @Override
    public void runOpMode() {

        telemetry.addData (name(0.03), limit(applyDeadZone(0.03)));
        telemetry.addData (name(-0.5), limit(applyDeadZone(-0.5)));
        telemetry.addData (name(1.7), limit(applyDeadZone(1.7)));
        telemetry.addData (name(-3.0), limit(applyDeadZone(-3.0)));
        telemetry.addData (name(0.4), limit(applyDeadZone(0.4)));
        telemetry.update();

        waitForStart();

    }

}
