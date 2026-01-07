package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDcMotor;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchDistanceSensor;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchIMU;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchServo;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchTouchSensor;

@Autonomous
public class StateInteger extends OpMode {
    TestBenchDcMotor motor = new TestBenchDcMotor();
    TestBenchDistanceSensor distance = new TestBenchDistanceSensor();
    TestBenchIMU imu = new TestBenchIMU();
    TestBenchServo servo = new TestBenchServo();
    TestBenchTouchSensor touch = new TestBenchTouchSensor();
    enum State{
        WAIT_FOR_A,
        WAIT_FOR_B,
        WAIT_FOR_X,
        FINISHED
    }
    State state = State.WAIT_FOR_A;

    @Override
    public void init() {
        motor.init(hardwareMap);
        distance.init(hardwareMap);
        imu.init(hardwareMap);
        servo.init(hardwareMap);
        touch.init(hardwareMap);
        state = State.WAIT_FOR_A;
    }

    @Override
    public void loop() {
        telemetry.addData("Cur State", state);
        switch (state) {
            case WAIT_FOR_A:
                telemetry.addLine("To exit state, press A");
                if(gamepad1.a) {
                    state = State.WAIT_FOR_B;
                }
                break;
            case WAIT_FOR_B:
                telemetry.addLine("To exit state, press b");
                if (gamepad1.b){
                    state = State.WAIT_FOR_X;
                }
                break;
            case WAIT_FOR_X:
                telemetry.addLine("To exit state, press x");
                if (gamepad1.x){
                    state = State.FINISHED;
                }
                break;
            default:
                telemetry.addLine("Auto state machine finished");
        }

    }
}
