package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBenchColor;

@TeleOp
public class ColorSensorTest extends OpMode {
TestBenchColor benchColor = new TestBenchColor();


    @Override
    public void init() {
        benchColor.init(hardwareMap);
    }

    @Override
    public void loop() {

    }
}
