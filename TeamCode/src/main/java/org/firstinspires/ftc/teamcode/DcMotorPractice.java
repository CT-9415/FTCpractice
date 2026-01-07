package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDcMotor;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchTouchSensor;

@TeleOp
public class DcMotorPractice extends OpMode {
TestBenchDcMotor benchDcMotor = new TestBenchDcMotor();
TestBenchTouchSensor benchTouchSensor = new TestBenchTouchSensor();
    @Override
    public void init() {
        benchDcMotor.init(hardwareMap);
        benchTouchSensor.init(hardwareMap);

    }

    @Override
    public void loop() {

       benchDcMotor.setMotorSpeed(gamepad1.left_stick_y);
       if (gamepad1.a){
           benchDcMotor.zeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
       }
       else if (gamepad1.b) {
           benchDcMotor.zeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
       }
        telemetry.addData("Motor Revs", benchDcMotor.getMotorRevs());

    }
}
