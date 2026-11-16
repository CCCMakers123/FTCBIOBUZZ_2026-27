package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Autonomous
public class StraightLineAuto extends OpMode
{
    StarterBotDrive drive = new StarterBotDrive();

    @Override
    public void init() {drive.init(hardwareMap);}


    @Override
    public void loop()
    {
       drive.drive(0.3,0.0,0.0);
    }
}
