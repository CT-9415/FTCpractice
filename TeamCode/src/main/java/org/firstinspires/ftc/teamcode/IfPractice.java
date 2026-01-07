package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class IfPractice extends OpMode {

    @Override
    public void init() {

    }


    @Override
    public void loop() {
        double motorSpeed = gamepad1.left_stick_y;
        boolean aPressed = gamepad1.a;
        if (!aPressed) {
            motorSpeed /= 2;
        }


        telemetry.addData("motor speed", motorSpeed);
    }
}
