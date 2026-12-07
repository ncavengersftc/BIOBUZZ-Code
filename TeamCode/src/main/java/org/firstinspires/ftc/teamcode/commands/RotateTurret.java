package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.subsystems.Vision;

public class RotateTurret extends CommandBase {
    private final Turret turret;
    private final Vision vision;

    /**
     * Creates an object of RotateTurret.
     *
     * @param turret Turret subsystem.
     * @param vision Vision subsystem.
     */
    public RotateTurret(Turret turret, Vision vision) {
        this.turret = turret;
        this.vision = vision;

        addRequirements(turret);
    }

    /**
     * Tracks AprilTag target using Limelight tx offset.
     */
    @Override
    public void execute() {
        turret.trackTarget(vision.getTx());
    }
}
