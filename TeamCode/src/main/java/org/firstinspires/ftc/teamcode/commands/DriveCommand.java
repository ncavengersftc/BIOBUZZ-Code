package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.subsystems.Drive;

public class DriveCommand extends CommandBase {

    private final Drive drive;
    private final GamepadEx driverOp;

    public DriveCommand(Drive drive, GamepadEx driver) {
        this.drive = drive;
        this.driverOp = driver;
        addRequirements(drive);
    }

    @Override
    public void execute() {
        double forward = -driverOp.getLeftY();
        double strafe = driverOp.getRightX();

        double turn = driverOp.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)
                - driverOp.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER);

        drive.drive(strafe, forward, turn);
    }

    @Override
    public void end(boolean interrupted) {
        drive.stop();
    }
}
