package org.firstinspires.ftc.teamcode.PIDF;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class kV extends OpMode {
    Flywheel flywheel = new Flywheel();

    public double kV = 0.01;
    public double kS = 0.033;
    private double targetVelocity;

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01, 0.1};
    int indx = 1;
    double currentStep = increments[indx];



    @Override
    public void init() {
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop() {
        double power = (kV * targetVelocity) + kS;
        flywheel.setFlywheelPower(power);

        telemetry.addData("kV", "%.6f", kV);
        telemetry.addData("Velocity", flywheel.getFlywheelVelocity());
        telemetry.addData("Step", "%.6f", increments[indx]);

        if (gamepad1.dpadUpWasPressed()) {
            kV += increments[indx];}
        if (gamepad1.dpadDownWasPressed()) {
            kV -= increments[indx];}
        if (gamepad1.bWasPressed()) {indx = (indx + 1) % increments.length;}
        if (gamepad1.aWasPressed()) {indx = (indx - 1) % increments.length;}
        if (gamepad1.x){targetVelocity = 1400;} else if (gamepad1.y) {targetVelocity = 700;}
    }
}
