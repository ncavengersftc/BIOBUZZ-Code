package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Turret;

public class ManualRotateTurret extends CommandBase {
    private final Turret turret;
    private final double degreesPerFrame;

    public ManualRotateTurret (Turret turret, double degreesPerFrame){
        this.turret = turret;
        this.degreesPerFrame = degreesPerFrame;

        addRequirements(turret);
    }

    @Override
    public void execute(){
        turret.setTargetAngle(turret.getCurrentDistance() + degreesPerFrame);
    }

}
