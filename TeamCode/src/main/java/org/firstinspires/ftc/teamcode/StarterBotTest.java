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

    @Override
    public void loop() {

        drive.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        drive.leftwheel.setPower(1.0);
        drive.rightwheel.setPower(1.0);
        drive.intakePower(IP);
        if (gamepad1.bWasPressed()) {IP = 1.0;}
        if (gamepad1.aWasPressed()) {IP = 0.0;}
        if (gamepad1.xWasPressed()) {IP = -1.0;}
        if (gamepad1.dpadDownWasPressed()) {SP -= 100;}
        if (gamepad1.dpadUpWasPressed()) {SP += 100;}
        if (gamepad1.right_bumper) {drive.windmill.setPower(1.0);} else {drive.windmill.setPower(0.0);}
        if (gamepad1.left_bumper) {flywheel.setVelocity(SP);} else {flywheel.setVelocity(0.0);}
        double actualVelocity = flywheel.getFlywheelVelocity();
        telemetry.addData("Velocity", "%.3f", actualVelocity);
    }
}
