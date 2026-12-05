package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.BallStopper;

public class StopBallStopper extends CommandBase {
    private final BallStopper ballStopper;

    /**
     * Creates an object of StopBallToTurret.
     *
     * @param ballStopper Ball stopper subsystem.
     */
    public StopBallStopper(BallStopper ballStopper){
        this.ballStopper = ballStopper;

        addRequirements(ballStopper);
    }

    /**
     * Stops the ball stopper servo.
     */
    @Override
    public void execute(){
        ballStopper.stop();
    }
}
