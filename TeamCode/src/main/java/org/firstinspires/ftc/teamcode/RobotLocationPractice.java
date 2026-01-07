package org.firstinspires.ftc.teamcode;

public class RobotLocationPractice {

    double angle;
    double x;
    double y;
    public RobotLocationPractice(double angle, double x, double y){
        this.angle = angle;
        this.x = x;
        this.y = y;


    }


    public double getHeading() {
        double angle= this.angle;
        while (angle > 180) {
            angle -= 360;
        }
        while (angle < -180){
            angle += 360;
        }
        return angle;


    }
    public void turnRobot(double angleChange){
        angle += angleChange;
    }


    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getAngle() {
        return angle;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }
    public void xMove(double xChange){
        x += xChange;

    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
    public void yMove(double yChange){
        y += yChange;


    }
}
