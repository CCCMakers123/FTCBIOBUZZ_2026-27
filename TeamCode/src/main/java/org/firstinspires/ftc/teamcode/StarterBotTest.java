package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.PIDF.Flywheel;

@TeleOp
public class StarterBotTest extends OpMode {
    double SP = 1200;
    double IP = 0;
    double WP = 900;
    StarterBotDrive drive = new StarterBotDrive();
    Flywheel flywheel = new Flywheel();

    @Override
    public void init() {drive.init(hardwareMap); flywheel.init(hardwareMap);}

//    double invert = 1;
    @Override
    public void loop()
    {
//        drive.drive((invert)*(-gamepad1.left_stick_y), (invert)*gamepad1.left_stick_x, gamepad1.right_stick_x);
        drive.drive((-gamepad1.left_stick_y),gamepad1.left_stick_x, gamepad1.right_stick_x);
        drive.intakePower(IP);
        double pushVelocity = (drive.leftGrip.getVelocity() + drive.rightGrip.getVelocity()) / 2;
        if (gamepad1.bWasPressed()) {IP = 1.0;}
        if (gamepad1.aWasPressed()) {IP = 0.0;}
        if (gamepad1.xWasPressed()) {IP = -1.0;}
        if (gamepad1.dpadDownWasPressed()) {SP -= 100;}
        if (gamepad1.dpadUpWasPressed()) {SP += 100;}
        if (gamepad1.dpadRightWasPressed()) {WP += 100;}
        if (gamepad1.dpadLeftWasPressed()) {WP -= 100;}
        if (gamepad1.right_bumper) {drive.push(WP);} else {drive.push(0);}
        if (gamepad1.left_bumper) {flywheel.setVelocity(SP);} else {flywheel.stopWheel();}
        double actualVelocity = flywheel.getFlywheelVelocity();
        telemetry.addData("Flywheel Velocity", "%.3f", actualVelocity);
        telemetry.addData("Pushwheel Velocity", "%.3f", pushVelocity);
//        if (gamepad1.dpadLeftWasPressed()) {invert = invert*-1;}


    }
}
