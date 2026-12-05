package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Hood;

public class StopHood extends CommandBase {
    private final Hood hood;

    /**
     * Creates an object of StopHood.
     *
     * @param hood Hood subsystem.
     */
    public StopHood(Hood hood){
        this.hood = hood;

        addRequirements(hood);
    }

    /**
     * Stops the hood servo.
     */
    @Override
    public void execute(){
        hood.stop();
    }
}
