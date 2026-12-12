package org.firstinspires.ftc.teamcode.PIDF;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.StarterBotDrive;
import org.firstinspires.ftc.teamcode.oldcode.DriveTest;

@TeleOp
public class kP extends OpMode
{
    Flywheel flywheel = new Flywheel();
    StarterBotDrive drive = new StarterBotDrive();

    public double kP = 0.0;
    public double kV = 0.000350;
    public double kS = 0.033;
    private double targetVelocity;

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01, 0.1};
    int indx = 1;
    double currentStep = increments[indx];



    @Override
    public void init() {
        flywheel.init(hardwareMap); drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        drive.push(0.5);
        double feedforward = (kV * targetVelocity) + kS;
        double error = targetVelocity - flywheel.getFlywheelVelocity();
        double feedback = error * kP;
        flywheel.setFlywheelPower(feedforward + feedback);

        telemetry.addData("kP", "%.6f", kP);
        telemetry.addData("Velocity", flywheel.getFlywheelVelocity());
        telemetry.addData("Step", "%.6f", increments[indx]);
        telemetry.addData("Target", targetVelocity);
        telemetry.addData("Error", error);

        if (gamepad1.dpadUpWasPressed()) {kP += increments[indx];}
        if (gamepad1.dpadDownWasPressed()) {kP -= increments[indx];}
        if (gamepad1.bWasPressed()) {indx = (indx + 1) % increments.length;}
        if (gamepad1.aWasPressed()) {indx = (indx - 1) % increments.length;}
        if (gamepad1.x){targetVelocity = 1400;} else if (gamepad1.y) {targetVelocity = 700;}
    }
}
