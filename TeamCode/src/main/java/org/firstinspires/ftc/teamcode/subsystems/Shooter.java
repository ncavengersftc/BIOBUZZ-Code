package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Constants;

public class Shooter extends SubsystemBase {
    private final MotorEx shooterMotor;

    private final PIDFController pidfController;

    /**
     * Creates the object Shooter.
     *
     * @param hardwareMap Connects java code to the robots physical hardware.
     */
    public Shooter(HardwareMap hardwareMap) {
        shooterMotor = new MotorEx(hardwareMap, "Shooter Motor", Constants.SHOOTER_TICKS_PER_SEC, 6000);


        shooterMotor.setInverted(true);


        pidfController = new PIDFController(Constants.FLYWHEEL_KP, Constants.FLYWHEEL_KI, Constants.FLYWHEEL_KD,Constants.FLYWHEEL_KF);
    }

    /**
     * Calculates the power needed using PIDF control to make the shooter motor reach the requested rps.
     *
     * @param rotationsPerSecond The speed at which the shooter motor should run at.
     */
    public void shoot(double rotationsPerSecond) {
        double targetTicks = rotationsPerSecond * Constants.SHOOTER_TICKS_PER_SEC;

        double currentVelocity = shooterMotor.getVelocity();
        double power = pidfController.calculate(currentVelocity, targetTicks);

        shooterMotor.set(power);

    }

    /**
     * Resets the PIDF controller and stops the shooter motor.
     */

    public void stop() {
        pidfController.reset();
        shooterMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);

        shooterMotor.set(0);

    }

    public void setPIDF() {
        shooterMotor.setVeloCoefficients(
                Constants.FLYWHEEL_KP,
                Constants.FLYWHEEL_KI,
                Constants.FLYWHEEL_KD
        );
    }

    public void setVelocity(double velocity) {
        shooterMotor.setVelocity(velocity);
    }

    public double getVelocity() {
        return shooterMotor.getVelocity();
    }
}
