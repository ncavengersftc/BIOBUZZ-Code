package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.Constants;

public class Shooter extends SubsystemBase {
    private final DcMotorEx outtakeMotorLeft;
    private final DcMotorEx outtakeMotorRight;
    private final PIDFController pidfController;

    /**
     * Creates the object Shooter.
     *
     * @param hardwareMap Connects java code to the robots physical hardware.
     */
    public Shooter(HardwareMap hMap) {
        outtakeMotorLeft = hMap.get(DcMotorEx.class, "Outtake Motor Left");
        outtakeMotorRight = hMap.get(DcMotorEx.class, "Outtake Motor Right");

        outtakeMotorLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        outtakeMotorRight.setDirection(DcMotorSimple.Direction.FORWARD);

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


    public void stop() {
        pidfController.reset();
        outtakeMotorLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        outtakeMotorRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        outtakeMotorLeft.setPower(0);
        outtakeMotorRight.setPower(0);
    }


    public double getAverageVelocity() {
        return ((outtakeMotorLeft.getVelocity() + outtakeMotorRight.getVelocity()) / 2) / 28;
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
