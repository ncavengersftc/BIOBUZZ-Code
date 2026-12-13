package org.firstinspires.ftc.teamcode.opmodes;


import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.CommandOpMode;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;

public class HoodTestOpMode extends CommandOpMode {
   private Servo hoodServo;
   private Shooter shooter;

    @Override
    public void initialize(){
    hoodServo = hardwareMap.get(Servo.class, "Hood Servo");
      hoodServo.setPosition(0);
      register(shooter);
      shooter.shoot(20);

    }

    public void run(){
        super.run();

    }
}


