package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class UseRobotLocationOpMode extends OpMode {
RobotLocationPractice robotLocationPractice = new RobotLocationPractice(0,0,0);
    @Override
    public void init() {
        robotLocationPractice.setAngle(0);
        robotLocationPractice.setX(0);
        robotLocationPractice.setY(0);

    }


    @Override
    public void loop() {
        if (gamepad1.a){
            robotLocationPractice.turnRobot(.1);
        } else if (gamepad1.b) {
            robotLocationPractice.turnRobot(-.1);
        }


        if (gamepad1.dpad_left) {
            robotLocationPractice.xMove(.1);
        }
        else if (gamepad1.dpad_right) {
            robotLocationPractice.xMove(-.1);
        }


        if (gamepad1.dpad_up){
            robotLocationPractice.yMove( -.1);
        }
        else if (gamepad1.dpad_down) {
            robotLocationPractice.yMove(.1);
        }
        telemetry.addData("heading", robotLocationPractice.getHeading());
        telemetry.addData("angle", robotLocationPractice.getAngle());
        telemetry.addData("x", robotLocationPractice.getX());
        telemetry.addData("y",robotLocationPractice.getY() );


    }
}
