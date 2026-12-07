package org.firstinspires.ftc.teamcode.opmodes.test;

import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

public class FlywheelTunerOpmode extends CommandOpMode {

    private Shooter shooter;
    private GamepadEx driver;
    public double highVelocity = 1500;
    public double lowVelocity = 900;
    double curTargetVelocity = highVelocity;
    double F = Constants.FLYWHEEL_KF;
    double P = Constants.FLYWHEEL_KP;
    double[] stepSizes = {10.00, 1.0, 0.1, 0.001, 0.0001};
    int stepIndex = 1;


    @Override
    public void initialize() {
        shooter = new Shooter(hardwareMap);
        telemetry.addLine("Init complete");

        driver = new GamepadEx(gamepad1);

        driver.getGamepadButton(GamepadKeys.Button.B)
                .whenPressed(new InstantCommand(() -> {
                    stepIndex = (stepIndex + 1) % stepSizes.length;
                }));

        driver.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(new InstantCommand(() -> {
                    F-= stepSizes[stepIndex];
                }));

        driver.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(new InstantCommand(() -> {
                    F+= stepSizes[stepIndex];
                }));

        driver.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new InstantCommand(() -> {
                    P+= stepSizes[stepIndex];
                }));

        driver.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(new InstantCommand(() -> {
                    P-= stepSizes[stepIndex];
                }));
        shooter.setPIDF();
    }

    @Override
    public void run() {
        shooter.setVelocity(curTargetVelocity);

        double curVelocity = shooter.getVelocity();
        double error = curTargetVelocity - curVelocity;

        telemetry.addData("Target Velocity", curTargetVelocity);
        telemetry.addData("Current Velocity", "%.2f", curVelocity);
        telemetry.addData("Error", "%.2f", error);
        telemetry.addLine("---------------");
        telemetry.addData("Tuning P", "%.4f (D-Pad U/D)",P);
        telemetry.addData("Tining F", "%.4f (D-Pad L/R)", F);
        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);
    }

}
