package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.BallStopper;

public class RotateBallStopper extends CommandBase {

    private final BallStopper ballStopper;
    private final double power;

    /**
     * Creates an object of RotateBallStopper.
     *
     * @param ballStopper Ball stopper subsystem.
     */
    public RotateBallStopper(BallStopper ballStopper, double power){
        this.ballStopper = ballStopper;
        this.power = power;

        addRequirements(ballStopper);
    }

    /**
     * Rotates the ball stopper at 25 percent power.
     */
    @Override
    public void execute(){
        ballStopper.transfer(power);
    }
}
