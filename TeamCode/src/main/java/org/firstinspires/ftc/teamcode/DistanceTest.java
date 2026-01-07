package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDistanceSensor;

@TeleOp
public class DistanceTest extends OpMode {
TestBenchDistanceSensor benchDistanceSensor = new TestBenchDistanceSensor();
double distance;
    @Override
    public void init() {
        benchDistanceSensor.init(hardwareMap);
    }


    @Override
    public void loop() {
        distance=benchDistanceSensor.getDistance();
        if (distance < 10){
            telemetry.addLine("TOO CLOSE!");
        }

        telemetry.addData("distance", benchDistanceSensor.getDistance());
    }
}
