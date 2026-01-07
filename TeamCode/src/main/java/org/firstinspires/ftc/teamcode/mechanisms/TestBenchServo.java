package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class TestBenchServo {

    private Servo servoPos;
    private CRServo servoCont;

    public void init(HardwareMap hardwareMap){
        servoPos=hardwareMap.get(Servo.class, "servo_pos");
        servoPos.scaleRange(.5,1);
        servoPos.setDirection(Servo.Direction.REVERSE);

        servoCont =hardwareMap.get(CRServo.class,"servo_cr");
        servoCont.setDirection(DcMotorSimple.Direction.REVERSE);


    }

    public void setServoPos(double angle) {
        servoPos.setPosition(angle);
    }

     public void setServoPower(double power){
        servoCont.setPower(power);
     }
}
