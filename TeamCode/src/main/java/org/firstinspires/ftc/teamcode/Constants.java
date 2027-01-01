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
    public static final double TURRET_FORWARD_OFFSET = 0;
    public static final double TURRET_SIDEWAYS_OFFSET = 0;
    public static final double TURRET_VISION_STEPS = 0.2;

    //**************************************HOOD****************************************************

    //**************************************FLYWHEEL************************************************

    public static final double FLYWHEEL_KF = 0.0001;
    public static final double FLYWHEEL_KP = 0.01;
    public static final double FLYWHEEL_KI = 0;
    public static final double FLYWHEEL_KD = 0;
    public static final double SHOOTER_TICKS_PER_SEC = 2800;

    //************************************VISION****************************************************
    public static final double CAMERA_FORWARD_OFFSET = 0.8; //inches
    public static final double CAMERA_SIDEWAYS_OFFSET = 0; //inches
    public static final double CAMERA_HEIGHT = 0; //inches
    public static final double CAMERA_YAW = 0; //degrees


    //how much we can trust vision for correcting odometry
    //0 being untrustworthy, 1 being trustworthy
    public static final double VISION_RELIANCE = 0.2;

    //this is to reject the vision measurements that are too far from odometry
    public static final double MAX_POSITION_ERROR = 24.0; //inches
    public static final double MAX_HEADING_ERROR = 45.0; //degrees

    public static final double MAX_STALENESS = 100; //ms

}
