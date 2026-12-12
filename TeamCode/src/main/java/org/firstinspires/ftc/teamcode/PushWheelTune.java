package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.PIDF.Flywheel;

@TeleOp
public class PushWheelTune extends OpMode
{
    public double HighVelocity = 1700;
    public double LowVelocity = 1600;
    double curTargetVelocity = HighVelocity;
    double F = 0;
    double P = 0;
    double D = 0;
    double[] stepSizes = {1000,100, 10.0, 1.0, 0.1, 0.001, 0.0001};
    int stepIndex = 1;
    private DcMotorEx leftGrip;
    private DcMotorEx rightGrip;

    Flywheel flywheel = new Flywheel();

    @Override
    public void init()
    {
        rightGrip = hardwareMap.get(DcMotorEx.class, "rightGrip");
        leftGrip = hardwareMap.get(DcMotorEx.class, "leftGrip");

        leftGrip.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightGrip.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, D, F);
        leftGrip.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        rightGrip.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        leftGrip.setDirection(DcMotorSimple.Direction.REVERSE);
        telemetry.addLine("init complete");
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop()
    {
        if(gamepad1.yWasPressed())
        {
            if(curTargetVelocity == HighVelocity)
            {
                curTargetVelocity = LowVelocity;

            }
            else
            {
                curTargetVelocity = HighVelocity;
            }
        }
        if (gamepad1.bWasPressed())
        {
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadLeftWasPressed())
        {
            F -= stepSizes[stepIndex];
        }
        if (gamepad1.dpadRightWasPressed())
        {
            F += stepSizes[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed())
        {
            P -= stepSizes[stepIndex];
        }
        if (gamepad1.dpadUpWasPressed())
        {
            P += stepSizes[stepIndex];
        }
        if (gamepad1.rightBumperWasPressed())
        {
            D += stepSizes[stepIndex];
        }
        if(gamepad1.leftBumperWasPressed())
        {
            D -= stepSizes[stepIndex];
        }

        // set new PIDF coefficents
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0, D, F);
        leftGrip.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        rightGrip.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        // set velocity
        leftGrip.setVelocity(curTargetVelocity);
        rightGrip.setVelocity(curTargetVelocity);

        double curVelocity = (leftGrip.getVelocity() + rightGrip.getVelocity())/2 ;
        double error = curTargetVelocity - curVelocity;

        flywheel.setVelocity(1100);

        telemetry.addData("Target Velocity", curTargetVelocity);
        telemetry.addData("Current Velocity", "%.2f", curVelocity);
        telemetry.addData("Error", "%.2f", error);
        telemetry.addLine("------------------------------------");
        telemetry.addData("Tuning P", "%.4f (D-Pad U/D", P);
        telemetry.addData("Tuning F", "%.4f (D-Pad L/R)", F);
        telemetry.addData("Tuning D", "%.4f (Right/Left Bumper)", D);
        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);
    }
}
