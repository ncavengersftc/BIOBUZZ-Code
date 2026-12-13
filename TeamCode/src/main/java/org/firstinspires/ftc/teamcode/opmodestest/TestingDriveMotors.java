package org.firstinspires.ftc.teamcode.opmodestest;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp(name = "Testing Drive Motors", group = "Test")
public class TestingDriveMotors extends CommandOpMode {
    private GamepadEx attachment;

    private MotorEx frontLeft;
    private MotorEx frontRight;
    private MotorEx backLeft;
    private MotorEx backRight;

    public static class RunMotor extends CommandBase {
        private final MotorEx motor;
        private final double power;

        public RunMotor(MotorEx motor, double power) {
            this.motor = motor;
            this.power = power;
        }

        @Override
        public void execute() {
            motor.set(power);
        }

        @Override
        public void end(boolean interrupted) {
            motor.set(0.0);
        }
    }

    @Override
    public void initialize() {
        attachment = new GamepadEx(gamepad1);

        frontLeft = new MotorEx(hardwareMap, "Front Left Motor", Motor.GoBILDA.RPM_312);
        frontRight = new MotorEx(hardwareMap, "Front Right Motor", Motor.GoBILDA.RPM_312);
        backLeft = new MotorEx(hardwareMap, "Back Left Motor", Motor.GoBILDA.RPM_312);
        backRight = new MotorEx(hardwareMap, "Back Right Motor", Motor.GoBILDA.RPM_312);

        attachment.getGamepadButton(GamepadKeys.Button.X)
                .toggleWhenPressed(new RunMotor(frontLeft, 0.5));

        attachment.getGamepadButton(GamepadKeys.Button.Y)
                .toggleWhenPressed(new RunMotor(frontRight, 0.5));

        attachment.getGamepadButton(GamepadKeys.Button.A)
                .toggleWhenPressed(new RunMotor(backLeft, 0.5));

        attachment.getGamepadButton(GamepadKeys.Button.B)
                .toggleWhenPressed(new RunMotor(backRight, 0.5));
    }

    @Override
    public void run() {
        super.run();
    }
}
