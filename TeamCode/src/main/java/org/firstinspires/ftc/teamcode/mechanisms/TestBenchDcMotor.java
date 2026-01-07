package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TestBenchDcMotor {
    private DcMotorEx motor;
    public double ticksPerRev;

    public void init(HardwareMap hardwareMap){
        motor = hardwareMap.get(DcMotorEx.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev=motor.getMotorType().getTicksPerRev();


    }

    public void setMotorSpeed(double speed){

        motor.setPower(speed);

    }

    public Double getMotorRevs() {
        return motor.getCurrentPosition()/ticksPerRev*(1+(46/17));
    }
    public void zeroPowerBehavior(DcMotorEx.ZeroPowerBehavior zeroBehavior ) {
        motor.setZeroPowerBehavior(zeroBehavior);

    }
}
