package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class VariablePractice extends OpMode {
    @Override
    public void init() {
        int teamNumber = 13193;
        double motorSpeed = .69;
        boolean clawOpen = false;
        String teamName = "Code Blue";
        int motorAngle = 69;

        telemetry.addData("team number", teamNumber);
        telemetry.addData("motor speed", motorSpeed);
        telemetry.addData("claw open", clawOpen);
        telemetry.addData("Team Name", teamName);
        telemetry.addData("motor angle", motorAngle);
    }


    @Override
    public void loop() {

    }
}
