package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.FlowerCollector;

public class StopFlowerCollector extends CommandBase {

    private final FlowerCollector flowerCollector;

    /**
     * Creates an object of StopFlowerCollector.
     *
     * @param flowerCollector Flower collector subsystem.
     */
    public StopFlowerCollector(FlowerCollector flowerCollector){
        this.flowerCollector = flowerCollector;

        addRequirements(flowerCollector);
    }

    /**
     * Stops the flower collector.
     */
    @Override
    public void execute(){
        flowerCollector.stop();
    }
}
