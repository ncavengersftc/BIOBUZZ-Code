package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Constants;


public class Hood extends SubsystemBase {
    private final ServoEx hoodServo;

    public Hood(HardwareMap hardwareMap){
        hoodServo = hardwareMap.get(ServoEx.class, "Hood Servo");
    }

    public void setPosition(double power){
        double clampedPower = Math.max(Constants.HOOD_MIN_ROTATIONS, Math.min(Constants.HOOD_MAX_ROTATIONS, power));
        hoodServo.set(clampedPower);
    }


    public void stop(){
        hoodServo.set(0);
    }
}

