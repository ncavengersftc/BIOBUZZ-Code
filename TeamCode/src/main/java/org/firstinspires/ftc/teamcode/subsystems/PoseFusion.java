package org.firstinspires.ftc.teamcode.subsystems;

import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Constants;

public class PoseFusion extends SubsystemBase {
    private final Odometry odometry;
    private final Vision vision;
    private Pose2D fusionPose;

    //the timestamp that the limelight had that the class processed
    private double lastVisionTimestamp = -1;

    public PoseFusion(Odometry odometry, Vision vision){
        this.odometry = odometry;
        this.vision = vision;

        fusionPose = odometry.getCurrentPosition();
    }

    public Pose2D getPose(){
        return fusionPose;
    }

    public double getX(){
        return fusionPose.getX(DistanceUnit.INCH);
    }

    public double getY(){
        return fusionPose.getY(DistanceUnit.INCH);
    }

    public double getHeading(){
        return fusionPose.getHeading(AngleUnit.DEGREES);
    }

    //calculates the shortest way to rotate from one heading to another
    private double angleDifference(double target, double current){
        double difference = target - current;

        while (difference > 180){
            difference -= 360;
        }

        while (difference < -180){
            difference += 360;
        }

        return difference;
    }

    //helps blend odometry with vision
    private void fuseVision() {
        Pose2D visionPose = vision.getRobotFieldPose();

        if (visionPose == null || vision.getTagCount() == 0) {
            return;
        }

        double staleness = vision.checkingValid();
        if (staleness < 0 || !Double.isFinite(staleness)){
            return;
        }

        if (staleness > Constants.MAX_STALENESS){
            return;
        }

        double timestamp = vision.getResultTimestamp();

        if (timestamp < 0 || !Double.isFinite(timestamp)) {
            return;
        }

        if (timestamp == lastVisionTimestamp) {
            return;
        }

        lastVisionTimestamp = timestamp;

        //get current odometry position
        Pose2D odometryPose = odometry.getCurrentPosition();

        double odomX = odometryPose.getX(DistanceUnit.INCH);
        double odomY = odometryPose.getY(DistanceUnit.INCH);
        double odomHeading = odometryPose.getHeading(AngleUnit.DEGREES);

        //gets megatag2 position
        double visionX = visionPose.getX(DistanceUnit.INCH);
        double visionY = visionPose.getY(DistanceUnit.INCH);
        double visionHeading = visionPose.getHeading(AngleUnit.DEGREES);

        //calculates position error
        double errorX = visionX - odomX;
        double errorY = visionY - odomY;

        double positionError = Math.hypot(errorX, errorY);
        double headingError = angleDifference(visionHeading, odomHeading);

        //rejects measurements that are too far from odometry
        if (positionError > Constants.MAX_POSITION_ERROR ||
                Math.abs(headingError) > Constants.MAX_HEADING_ERROR) {
            return;
        }


        //position correction
        double fusedX = odomX + Constants.VISION_RELIANCE * errorX;
        double fusedY = odomY + Constants.VISION_RELIANCE * errorY;

        //heading correction
        double fusedHeading = odomHeading + Constants.VISION_RELIANCE * headingError;

        fusedHeading = (fusedHeading + 360) % 360;

        fusionPose = new Pose2D(DistanceUnit.INCH, fusedX, fusedY, AngleUnit.DEGREES, fusedHeading);

        odometry.setPosition(fusionPose);
    }

        @Override
        public void periodic(){
            fusionPose = odometry.getCurrentPosition();
            fuseVision();
        }

}
