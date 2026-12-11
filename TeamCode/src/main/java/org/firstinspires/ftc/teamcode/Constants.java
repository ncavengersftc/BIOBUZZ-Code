package org.firstinspires.ftc.teamcode;

public class Constants {

    //********************************************TURRET********************************************
    public static final double TURRET_MIN_DEG = -70.0;
    public static final double TURRET_MAX_DEG = 70.0;
    public static final double TURRET_KP = 0.04;
    public static final double TURRET_TOLERANCE_TICKS = 10.0;
    public static final double TURRET_VISION_TOLERANCE_DEG = 1.0;
    public static final double TURRET_MAX_POWER = 1.0;
    public static final double TURRET_DEGREES_PER_TICK = (360.0 / 1425.1) * (64.0 / 176.0);
    public static final double TURRET_VISION_STEPS = 0.2;

    //**************************************HOOD****************************************************

    public static final double HOOD_MIN_ROTATIONS = 0.1;
    public static final double HOOD_MAX_ROTATIONS = 0.67;

    //**************************************FLYWHEEL************************************************

    public static final double FLYWHEEL_KF = 0.0001;
    public static final double FLYWHEEL_KP = 0.01;
    public static final double FLYWHEEL_KI = 0;
    public static final double FLYWHEEL_KD = 0;
    public static final double SHOOTER_TICKS_PER_SEC = 2800;




}
