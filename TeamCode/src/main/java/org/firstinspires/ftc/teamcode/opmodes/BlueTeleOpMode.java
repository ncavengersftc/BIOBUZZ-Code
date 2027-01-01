package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.commands.DriveCommand;
import org.firstinspires.ftc.teamcode.commands.FlowerCollectPollen;
import org.firstinspires.ftc.teamcode.commands.IntakeTransferPollen;
import org.firstinspires.ftc.teamcode.commands.ManualRotateTurret;
import org.firstinspires.ftc.teamcode.commands.RotateBallStopper;
import org.firstinspires.ftc.teamcode.commands.RotateHood;
import org.firstinspires.ftc.teamcode.commands.RotateTurret;
import org.firstinspires.ftc.teamcode.commands.ShootPollen;
import org.firstinspires.ftc.teamcode.commands.StopBallStopper;
import org.firstinspires.ftc.teamcode.commands.StopFlowerCollector;
import org.firstinspires.ftc.teamcode.commands.StopHood;
import org.firstinspires.ftc.teamcode.commands.StopIntakeTransfer;
import org.firstinspires.ftc.teamcode.commands.StopShooter;
import org.firstinspires.ftc.teamcode.subsystems.BallStopper;
import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.FlowerCollector;
import org.firstinspires.ftc.teamcode.subsystems.Hood;
import org.firstinspires.ftc.teamcode.subsystems.IntakeTransfer;
import org.firstinspires.ftc.teamcode.subsystems.Odometry;
import org.firstinspires.ftc.teamcode.subsystems.PoseFusion;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.subsystems.Vision;

@TeleOp(name = "BlueTeleOpMode", group = "Main")
public class BlueTeleOpMode extends CommandOpMode {
    private GamepadEx driver;
    private GamepadEx attachment;
    private IntakeTransfer intakeTransfer;
    private Shooter shooter;
    private FlowerCollector flowerCollector;
    private Hood hood;
    // private BallStopper ballStopper;
    private Odometry odometry;
    private Turret turret;
    private Vision vision;
    private PoseFusion poseFusion;
    private Drive drive;

    /**
     * Both gamepads, intake, default commands are being initialized and subsystems are being assigned to a button on the gamepad.
     */
    @Override
    public void initialize() {
        driver = new GamepadEx(gamepad1);
        attachment = new GamepadEx(gamepad2);

        intakeTransfer = new IntakeTransfer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        drive = new Drive(hardwareMap);
        flowerCollector = new FlowerCollector(hardwareMap);
        hood = new Hood(hardwareMap);
        // ballStopper = new BallStopper(hardwareMap);
        odometry = new Odometry(hardwareMap, 0.2, -0.2);
        turret = new Turret(hardwareMap);
        vision = new Vision(hardwareMap, 1, odometry, turret);
        poseFusion = new PoseFusion(hardwareMap, odometry, vision);

        // Register subsystems
        register(drive, intakeTransfer, shooter, turret, flowerCollector, hood, vision, odometry, poseFusion);

        intakeTransfer.setDefaultCommand(new StopIntakeTransfer(intakeTransfer));
        shooter.setDefaultCommand(new StopShooter(shooter));
        turret.setDefaultCommand(new RotateTurret(turret, vision));
        drive.setDefaultCommand(new DriveCommand(drive, driver));
        flowerCollector.setDefaultCommand(new StopFlowerCollector(flowerCollector));
        hood.setDefaultCommand(new StopHood(hood));
        // ballStopper.setDefaultCommand(new StopBallStopper(ballStopper));

        attachment.getGamepadButton(GamepadKeys.Button.A)
                .toggleWhenPressed(new IntakeTransferPollen(intakeTransfer, 0.25));

        attachment.getGamepadButton(GamepadKeys.Button.B)
                .toggleWhenPressed(new ShootPollen(shooter, 40));

        attachment.getGamepadButton(GamepadKeys.Button.Y)
                .toggleWhenPressed(new RotateTurret(turret, vision));

        //attachment.getGamepadButton(GamepadKeys.Button.X)
        // .toggleWhenPressed(new RotateBallStopper(ballStopper, 0.25));

        attachment.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .toggleWhenPressed(new FlowerCollectPollen(flowerCollector, 0.25));

        attachment.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .toggleWhenPressed(new FlowerCollectPollen(flowerCollector, -0.25));

        attachment.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .toggleWhenPressed(new RotateHood(hood, 0.4));

       // attachment.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
              //  .toggleWhenPressed(new RotateHood(hood, -0.4));

        // Gamepad 2 Bumpers manually override turret direction while held
        attachment.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whileHeld(new ManualRotateTurret(turret, -2.0));

        attachment.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whileHeld(new ManualRotateTurret(turret, 2.0));

        attachment.getGamepadButton(GamepadKeys.Button.X)
                .whileHeld(new IntakeTransferPollen(intakeTransfer,-0.75));

        attachment.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .toggleWhenPressed(new FlowerCollectPollen(flowerCollector, 0));


    }



    /**
     * Everything that was initialized starts to run.
     */
    @Override
    public void run() {
        super.run();
    }
}


