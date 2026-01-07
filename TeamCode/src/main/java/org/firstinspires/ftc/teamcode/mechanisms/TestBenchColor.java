package org.firstinspires.ftc.teamcode.mechanisms;

import android.content.pm.LauncherApps;

import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

public class TestBenchColor {
    NormalizedColorSensor colorSensor;
    public enum DetectedColors{
        RED,
        BLUE,
        YELLOW,
        UNKNOWN
    }
    public void init(HardwareMap hardwareMap){
        colorSensor=hardwareMap.get(NormalizedColorSensor.class,"color_sensor");
    }

    public DetectedColors getDetectedColor(){
        NormalizedRGBA colors = colorSensor.getNormalizedColors();
        float normRed = colors.red/ colors.alpha;
        float normGreen = colors.green/colors.alpha;
        float normBlue = colors.blue/colors.alpha;

    }


}
