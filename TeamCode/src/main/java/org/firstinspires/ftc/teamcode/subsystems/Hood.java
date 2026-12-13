package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class Hood extends SubsystemBase {
    private final Servo hoodServo;

    public Hood(HardwareMap hardwareMap){
        hoodServo = hardwareMap.get(Servo.class, "Hood Servo");
    }

    public void setPower(double position){
        hoodServo.setPosition(position);
    }

    public void setPosition(double power){
        setPower(power);
    }

    public void stop(){
        hoodServo.setPosition(0);
    }
}

