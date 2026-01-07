package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchTouchSensor;

@TeleOp
public class TouchSensorPractice extends OpMode {
TestBenchTouchSensor bench = new TestBenchTouchSensor();
    @Override
    public void init() {
        bench.init(hardwareMap);

    }


    @Override
    public void loop() {
        if (bench.isTouchSensorPressed()){
            telemetry.addData("Touch Sensor", "Pressed!");
        }
        else {
            telemetry.addData("Touch Sensor", "Unpressed!");
        }


    }
}

