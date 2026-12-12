package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class StarterBotDrive {


    private DcMotor leftFrontDrive;
    private DcMotor leftBackDrive;
    private DcMotor rightFrontDrive;
    private DcMotor rightBackDrive;
    public DcMotorEx intake;
    public DcMotorEx rightGrip;
    public DcMotorEx leftGrip;


    public void init(HardwareMap hwMap)
    {
        leftFrontDrive = hwMap.get(DcMotor.class, "left_front_drive");
        rightFrontDrive = hwMap.get(DcMotor.class, "right_front_drive");
        leftBackDrive = hwMap.get(DcMotor.class, "left_back_drive");
        rightBackDrive = hwMap.get(DcMotor.class, "right_back_drive");
        intake = hwMap.get(DcMotorEx.class, "intake");


        PIDFCoefficients wheelPID = new PIDFCoefficients(20,0,0,12.571);
        rightGrip = hwMap.get(DcMotorEx.class, "rightGrip");
        leftGrip = hwMap.get(DcMotorEx.class, "leftGrip");
        leftGrip.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, wheelPID);
        rightGrip.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, wheelPID);


        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);
        leftGrip.setDirection(DcMotorSimple.Direction.REVERSE);

        leftFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightGrip.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftGrip.setMode(DcMotor.RunMode.RUN_USING_ENCODER);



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

    public void intakePower (double power) {intake.setPower(-power);}
    public void push (double velocity) {leftGrip.setVelocity(velocity); rightGrip.setVelocity(velocity);}

}
