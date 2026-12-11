package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.PIDF.Flywheel;

@TeleOp
public class StarterBotTest extends OpMode {
    double SP = 1400;
    double IP = 0;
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
        if (gamepad1.bWasPressed()) {IP = 1.0;}
        if (gamepad1.aWasPressed()) {IP = 0.0;}
        if (gamepad1.xWasPressed()) {IP = -1.0;}
        if (gamepad1.dpadDownWasPressed()) {SP -= 100;}
        if (gamepad1.dpadUpWasPressed()) {SP += 100;}
        if (gamepad1.left_bumper) {flywheel.setVelocity(SP);} else {flywheel.setVelocity(0.0);}
        double actualVelocity = flywheel.getFlywheelVelocity();
        telemetry.addData("Velocity", "%.3f", actualVelocity);
//        if (gamepad1.dpadLeftWasPressed()) {invert = invert*-1;}
        if (gamepad1.right_bumper) {drive.push(1.0);} else {drive.push(0.0);}

    }
}
