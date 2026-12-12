package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.subsystems.Hood;

public class RotateHood extends CommandBase {
    private final Hood hood;

    private final double power;

    /**
     * Creates the object of Hood.
     *
     * @param hood Hood Servo.
     * @param power Power to set the hood CR Servo.
     */
    public RotateHood(Hood hood, double power){
        this.hood = hood;
        this.power = power;

        addRequirements(hood);
    }

    /**
     * The Hood Servo turns at the specified power.
     */
    @Override
    public void execute(){
        hood.setPower(power);
    }
}
