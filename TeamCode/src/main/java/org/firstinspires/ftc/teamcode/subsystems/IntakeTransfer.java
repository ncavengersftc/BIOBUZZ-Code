package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class IntakeTransfer extends SubsystemBase {
    private final MotorEx intakeTransferMotor;

    /**
     * Creates the object of IntakeTransfer.
     *
     * @param hardwareMap Connects java code to the robots physical hardware.
     */
    public IntakeTransfer(HardwareMap hardwareMap) {
        intakeTransferMotor = new MotorEx(hardwareMap, "Intake Motor", Motor.GoBILDA.RPM_1620);
        intakeTransferMotor.setInverted(false);
    }

    /**
     * Sets the intakeTransfer motor power to a specific value.
     *
     * @param power The power at which the intake transfer motor should run.
     */
    public void intakeTransfer(double power) {
        intakeTransferMotor.set(power);
    }

    /**
     * The IntakeTransfer motor stops rotating, while going on a FLOAT setting.
     */
    public void stop() {
        intakeTransferMotor.set(0);
        intakeTransferMotor.setZeroPowerBehavior(MotorEx.ZeroPowerBehavior.FLOAT);
    }
}
