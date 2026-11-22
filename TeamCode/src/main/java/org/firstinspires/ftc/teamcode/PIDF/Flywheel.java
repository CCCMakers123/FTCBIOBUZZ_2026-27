package org.firstinspires.ftc.teamcode.PIDF;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Flywheel
{
    private DcMotorEx Flywheel;

    private double kV = 0.000350,kS = 0.033,kP = 0.00051;

    public void init(HardwareMap fMap)
    {
        Flywheel = fMap.get(DcMotorEx.class,"launcher");
        Flywheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void setFlywheelPower(double power)
    {
        Flywheel.setPower(power);
    }

    public double getFlywheelVelocity()
    {
        return Flywheel.getVelocity();
    }

    public void stopWheel()
    {
        Flywheel.setPower(0.0);
    }

    public void setVelocity(double velocity)
    {
        double error = velocity - Flywheel.getVelocity();
        double FeedForward = (kV * velocity) + kS;
        double Feedback = error * kP;
        double power = FeedForward + Feedback;
        Flywheel.setPower(power);
    }
}
