package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
public class ShootPollen extends CommandBase {
    private final Shooter shooter;
    private final double rotationsPerSecond;

    /**
     * Creates an object of ShootPollen.
     *
     * @param shooter Shooter subsystem.
     */

    public ShootPollen(Shooter shooter, double rotationsPerSecond) {

        this.shooter = shooter;
        this.rotationsPerSecond = rotationsPerSecond;

        addRequirements(shooter);
    }

    /**
     * Shooter shoots the pollen at 25 rotations per second.
     */
    @Override
    public void execute() {
        shooter.shoot(rotationsPerSecond);
    }
}

