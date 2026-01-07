package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchServo;

@TeleOp
public class ServoExamples extends OpMode {
    TestBenchServo benchServo = new TestBenchServo();
    double leftTrigger, rightTrigger;



    @Override
    public void init() {
        benchServo.init(hardwareMap);
        leftTrigger =0;
        rightTrigger = 0;
    }


    @Override
    public void loop() {
        leftTrigger = gamepad1.left_trigger;
        rightTrigger = gamepad1.right_trigger;
        benchServo.setServoPower(rightTrigger);
        benchServo.setServoPos(leftTrigger);



    }
}
