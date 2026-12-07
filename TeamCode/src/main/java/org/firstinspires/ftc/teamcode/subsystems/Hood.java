package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.wpilibcontroller.ElevatorFeedforward;

import org.firstinspires.ftc.teamcode.Constants;

public class Hood extends SubsystemBase {
    private final CRServo hoodServo;
    private final ElevatorFeedforward elevatorFeedforward;

    /**
     * Creates the object of Hood.
     *
     * @param hardwareMap Connects java code to the robots physical hardware.
     */
    public Hood(HardwareMap hardwareMap) {
        hoodServo = hardwareMap.get(CRServo.class, "Hood Servo");
        elevatorFeedforward = new ElevatorFeedforward (Constants.POWER_FIGHT_GRAVITY, Constants.POWER_FOR_ACCELERATION, Constants.POWER_MAINTAIN_SPEED, Constants.POWER_OVERCOME_FRICTION);
    }

    /**
     * Sets the hood servo's power to the value, can control its direction and speed of rotation.
     *
     * @param power The power to send to the hood servo.
     */
    public void turn(double power) {
        hoodServo.setPower(power);
    }

    public void setElevatorFeedforward(double velocity, double acceleration){
        double power = elevatorFeedforward.calculate(velocity, acceleration);
        hoodServo.setPower(power);
    }

    /**
     * The Hood stops moving.
     */
    public void stop() {
        hoodServo.setPower(0);
    }
}
