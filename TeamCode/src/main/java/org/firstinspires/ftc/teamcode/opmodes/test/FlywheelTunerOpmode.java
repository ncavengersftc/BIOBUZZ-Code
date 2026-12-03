package org.firstinspires.ftc.teamcode.opmodes.test;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

public class FlywheelTunerOpmode extends OpMode {

    private Shooter shooter;
    public double highVelocity = 1500;
    public double lowVelocity = 900;
    double curTargetVelocity = highVelocity;
    double F = Constants.FLYWHEEL_KF;
    double P = Constants.FLYWHEEL_KP;
    double[] stepSizes = {10.00, 1.0, 0.1, 0.001, 0.0001};
    int stepIndex = 1;


    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);
        telemetry.addLine("Init complete");
    }

    @Override
    public void loop() {
        // get gamepad commands, set target velocity, update telemetry
        if (gamepad1.yWasPressed()) {
            if (curTargetVelocity == highVelocity) {
                curTargetVelocity = lowVelocity;
            } else {curTargetVelocity = highVelocity;}
        }

        if (gamepad1.backWasPressed()) {
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadLeftWasPressed()) {
            F -= stepSizes[stepIndex];
        }

        if (gamepad1.dpadRightWasPressed()) {
            F += stepSizes[stepIndex];
        }

        if (gamepad1.dpadUpWasPressed()) {
            P += stepSizes[stepIndex];
        }

        if (gamepad1.dpadDownWasPressed()) {
            P -= stepSizes[stepIndex];
        }

    }
}
