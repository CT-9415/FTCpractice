package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class GamepadPractice extends OpMode {
    @Override
    public void init() {

    }


    @Override
    public void loop() {
        double speedForwardR = -gamepad1.right_stick_y;
        double speedForwardL = -gamepad1.left_stick_y;
        double differenceLxRx = gamepad1.left_stick_x - gamepad1.right_stick_x;
        double sumTrigger = gamepad1.left_trigger + gamepad1.right_trigger;




        telemetry.addData("lx", gamepad1.left_stick_x);
        telemetry.addData("ly", speedForwardL);
        telemetry.addData("a button", gamepad1.a);
        telemetry.addData("rx", gamepad1.right_stick_x);
        telemetry.addData("ry", speedForwardR);
        telemetry.addData("b", gamepad1.b);
        telemetry.addData("difference in x values", differenceLxRx);
        telemetry.addData("sum trigger", sumTrigger);
    }
}
