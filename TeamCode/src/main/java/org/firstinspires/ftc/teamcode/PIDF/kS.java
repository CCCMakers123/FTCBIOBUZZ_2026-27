package org.firstinspires.ftc.teamcode.PIDF;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class kS extends OpMode {
    Flywheel flywheel = new Flywheel();

    public double kS = 0;

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01, 0.1};
    int indx = 1;
    double currentStep = increments[indx];


    @Override
    public void init() {
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop() {
        flywheel.setFlywheelPower(kS);

        telemetry.addData("ks", "%.6f", kS);
        telemetry.addData("Velocity", flywheel.getFlywheelVelocity());
        telemetry.addData("Step", "%.6f", increments[indx]);

        if (gamepad1.dpadUpWasPressed()) {kS += increments[indx];}
        if (gamepad1.dpadDownWasPressed()) {kS -= increments[indx];}
        if (gamepad1.bWasPressed()) {indx = (indx + 1) % increments.length;}
        if (gamepad1.aWasPressed()) {indx = (indx - 1) % increments.length;}
    }
}
