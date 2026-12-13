package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Drive extends SubsystemBase {

    private final MotorEx frontLeft;
    private final MotorEx frontRight;
    private final MotorEx backLeft;
    private final MotorEx backRight;

    public Drive(HardwareMap hardwareMap) {
        frontLeft = new MotorEx(hardwareMap, "Front Left Motor", Motor.GoBILDA.RPM_312);
        frontRight = new MotorEx(hardwareMap, "Front Right Motor", Motor.GoBILDA.RPM_312);
        backLeft = new MotorEx(hardwareMap, "Back Left Motor", Motor.GoBILDA.RPM_312);
        backRight = new MotorEx(hardwareMap, "Back Right Motor", Motor.GoBILDA.RPM_312);

        frontLeft.setInverted(false);
        frontRight.setInverted(true);
        backLeft.setInverted(false);
        backRight.setInverted(true);
    }

    public void drive(double strafe, double forward, double turn) {
        double frontLeftPower = forward + strafe + turn;
        double frontRightPower = forward - strafe - turn;
        double backLeftPower = forward - strafe + turn;
        double backRightPower = forward + strafe - turn;

        double max = Math.max(1.0, Math.max(
                Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower)),
                Math.max(Math.abs(backLeftPower), Math.abs(backRightPower))
        ));

        frontLeft.set(frontLeftPower / max);
        frontRight.set(frontRightPower / max);
        backLeft.set(backLeftPower / max);
        backRight.set(backRightPower / max);
    }

    public void stop() {
        drive(0, 0, 0);
    }
}
