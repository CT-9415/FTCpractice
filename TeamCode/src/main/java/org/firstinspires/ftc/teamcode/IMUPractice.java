package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDcMotor;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchIMU;

@TeleOp
public class IMUPractice extends OpMode {
TestBenchIMU benchIMU = new TestBenchIMU();
TestBenchDcMotor benchDcMotor = new TestBenchDcMotor();

    @Override
    public void init() {
        benchIMU.init(hardwareMap);
        benchDcMotor.init(hardwareMap);

    }

    @Override
    public void loop() {
        double heading = benchIMU.getHeading();
        if (heading <= .5 && heading >= -.5){
            benchDcMotor.setMotorSpeed(0);
        }
        else if (heading < -.5) {
            benchDcMotor.setMotorSpeed(1);
        }
        else if (heading > .5) {
            benchDcMotor.setMotorSpeed(-1);
        }


        telemetry.addData("heading", benchIMU.getHeading());
    }
}
