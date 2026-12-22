package org.firstinspires.ftc.teamcode.opmodestest;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;

import org.firstinspires.ftc.teamcode.subsystems.Odometry;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.subsystems.Vision;

@TeleOp(name = "New Turret Test", group = "Test")
public class NewTurretTestOpMode extends CommandOpMode {
    private Turret turret;
    private Vision vision;
    private Odometry odometry;

    @Override
    public void initialize() {
        turret = new Turret(hardwareMap);
        vision = new Vision(hardwareMap, 0, odometry, turret);
        
        // Start centered at 0 degrees instead of shooting to max angle
        turret.setTargetAngle(0);

        telemetry.addData("Status", "Dashboard Initialized");
        telemetry.update();

        register(turret);
        register(vision);
    }

    @Override
    public void run() {
        super.run();
        
        // Continuously track AprilTag tx offset
        turret.trackTarget(vision.getTx());

        telemetry.addData("Limelight tx Offset", vision.getTx());
        telemetry.addData("Turret Angle", turret.getCurrentDistance());
        telemetry.addData("Turret at Target", turret.atTarget());
        telemetry.addData("Turret Ticks", turret.getCurrentTicks());
        telemetry.addData("Distance from tag (m)", vision.getDistance());
        telemetry.update();
    }
}
