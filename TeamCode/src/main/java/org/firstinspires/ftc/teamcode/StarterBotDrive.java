package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class StarterBotDrive {

    PIDFCoefficients pidfCoefficients = new PIDFCoefficients(311,0,0.8,12.4);
    private DcMotor leftFrontDrive;
    private DcMotor leftBackDrive;
    private DcMotor rightFrontDrive;
    private DcMotor rightBackDrive;
    public DcMotorEx launcher;
    public DcMotorEx intake;

    public DcMotor windmill;

    public CRServo leftwheel;
    public CRServo rightwheel;

    public void init(HardwareMap hwMap)
    {
        leftFrontDrive = hwMap.get(DcMotor.class, "left_front_drive");
        rightFrontDrive = hwMap.get(DcMotor.class, "right_front_drive");
        leftBackDrive = hwMap.get(DcMotor.class, "left_back_drive");
        rightBackDrive = hwMap.get(DcMotor.class, "right_back_drive");
        intake = hwMap.get(DcMotorEx.class, "intake");
        launcher = hwMap.get(DcMotorEx.class, "launcher");
        windmill = hwMap.get(DcMotor.class, "windmill");
        leftwheel = hwMap.get(CRServo.class, "leftgrip");
        rightwheel = hwMap.get(CRServo.class, "rightgrip");


        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);

        leftFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        windmill.setMode(DcMotor.RunMode.RUN_USING_ENCODER);



    }

    public void drive(double forward, double strafe, double rotate)
    {
        double frontLeftPower = forward + strafe + rotate;
        double backLeftPower = forward - strafe + rotate;
        double frontRightPower = forward - strafe - rotate;
        double backRightPower = forward + strafe - rotate;
        double maxPower = 1.0;
        double maxSpeed = 1.0;
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        leftFrontDrive.setPower(maxSpeed * (frontLeftPower/maxPower));
        leftBackDrive.setPower(maxSpeed * (backLeftPower/maxPower));
        rightFrontDrive.setPower(maxSpeed * (frontRightPower/maxPower));
        rightBackDrive.setPower(maxSpeed * (backRightPower/maxPower));
    }

    public void intakePower (double power)
    {
        intake.setPower(-power);
        leftwheel.setPower(-power);
        rightwheel.setPower(power);
    }
}
