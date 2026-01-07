package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class TeamMemberPractice extends OpMode {
   boolean initDone;




    @Override
    public void init() {
        telemetry.addData("init", initDone);
        initDone=true;

    }

    double squareInputWithSign(double input){
        double output = input*input;
        if (input < 0) {
            output *= -1;
        }
        return output;

    }


    @Override
    public void loop() {
        telemetry.addData("init", initDone);

        double axisY = gamepad1.left_stick_y;
        telemetry.addData("left stick normal", axisY);

        axisY=squareInputWithSign(axisY);
        telemetry.addData("left stick modified", axisY);

    }
}



