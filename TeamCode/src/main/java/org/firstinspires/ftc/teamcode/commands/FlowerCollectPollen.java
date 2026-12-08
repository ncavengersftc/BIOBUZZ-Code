package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.subsystems.FlowerCollector;

public class FlowerCollectPollen extends CommandBase {
    private final FlowerCollector flowerCollector;
    private final double power;

    /**
     * Creates an object of Flower Collector.
     *
     * @param flowerCollector Flower Collector subsystem.
     */
    public FlowerCollectPollen(FlowerCollector flowerCollector, double power){
        this.flowerCollector = flowerCollector;
        this.power = power;

        addRequirements(flowerCollector);
    }

    /**
     * The Flower Collector collects the pollen at a speed of 25 percent.
     */
    @Override
    public void execute(){
        flowerCollector.collect(power);
    }
}

