package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Constants;


public class Vision extends SubsystemBase {
    private final Limelight3A limelight;
    private final Odometry odometry;

    private LLResult result;

    private final Turret turret;

    private static final double mountAngle = 25.0; // Camera mounting angle (degrees)
    private static final double heightFromGround = 20.0; // Camera height (inches)
    private static final double heightOfTarget = 60.0; // Target height (inches)

    /**
     * Creates the object of Vision.
     *
     * @param hardwareMap Connects java code to the robots physical hardware.
     */
    public Vision(HardwareMap hardwareMap, int Pipeline, Odometry odometry, Turret turret) {
        limelight = hardwareMap.get(Limelight3A.class, "Limelight");
        this.odometry = odometry;
        this.turret = turret;

        limelight.pipelineSwitch(Pipeline);
        limelight.start();


    }


    /**
     * Calculates the distance to the AprilTag using the Limelight's vertical angle and the known mounting and target heights.
     *
     * @return Distance to the target in inches, or NaN if no valid target is detected.
     */
    public double getDistance() {
        if (result == null || !result.isValid()) {
            return Double.NaN;
        }

        // The angle to the april tags
        double limelightToTargetDegrees = result.getTy();
        // Calculate angle to target
        double angleToGoalDegrees = mountAngle + limelightToTargetDegrees;
        // Convert degrees to radians
        double angleToGoalRadians = Math.toRadians(angleToGoalDegrees);
        // Calculate horizontal distance in inches
        return (heightOfTarget - heightFromGround) / Math.tan(angleToGoalRadians);
    }

    /**
     * Gets the horizontal offset of the Limelight and target (tx).
     *
     * @return Horizontal offset in degrees, or NaN if no valid target is detected.
     */
    public double getTx() {
        if (result == null || !result.isValid() || Double.isInfinite(result.getTx())) {
            return Double.NaN;
        }

        return result.getTx();
    }

    public void updateRobotOrientation() {
        double heading = odometry.getHeading();

        limelight.updateRobotOrientation(heading);
    }

    public Pose3D getMegaTag2Pose() {
        if (result == null || !result.isValid()) {
            return null;
        }
        return result.getBotpose_MT2();
    }

    public int getTagCount() {
        if (result == null || !result.isValid()) {
            return 0;
        }
        return result.getFiducialResults().size();
    }

    public double getCameraYaw() {
        return turret.getCurrentDistance() + Constants.CAMERA_YAW;
    }

    //the [] means that you are storing an array of variables instead of having the define each one
    //this method tries to get the camera position on the robot, even when the turret is rotating
    public double[] getCameraPosition() {
        double turretAngle = Math.toRadians(turret.getCurrentDistance());

        double cameraForward =
                Constants.TURRET_FORWARD_OFFSET
                        + Constants.CAMERA_FORWARD_OFFSET * Math.cos(turretAngle)
                        - Constants.CAMERA_SIDEWAYS_OFFSET * Math.sin(turretAngle);

        double cameraSideways =
                Constants.TURRET_SIDEWAYS_OFFSET
                        + Constants.CAMERA_FORWARD_OFFSET * Math.sin(turretAngle)
                        + Constants.CAMERA_SIDEWAYS_OFFSET * Math.cos(turretAngle);

        double cameraHeight = Constants.CAMERA_HEIGHT;

        return new double[]{
                cameraForward,
                cameraSideways,
                cameraHeight
        };
    }

    //pose 2d because the robot technically drives on a 2d field (no z coordinate needed)
    public Pose2D getRobotFieldPose() {
        Pose3D cameraPose = getMegaTag2Pose();
        if (cameraPose == null || getTagCount() == 0) {
            return null;
        }

        //the camera field coordinates are being converted from meters to inches
        double robotFieldX = cameraPose.getPosition().x * 39.37;
        double robotFieldY = cameraPose.getPosition().y * 39.37;

        //rotating the offset into field coordinates using the robot's heading
        double robotHeading = cameraPose.getOrientation().getYaw(AngleUnit.DEGREES);

        return new Pose2D(DistanceUnit.INCH, robotFieldX, robotFieldY, AngleUnit.DEGREES, robotHeading);

    }
    public double getResultTimestamp() {

        if (result == null || !result.isValid()) {
            return -1;
        }

        return result.getTimestamp();
    }

    public double checkingValid(){
      if (result == null){
          return Double.NaN;
      }

      if (!result.isValid()){
          return Double.NaN;
      }

      if (getResultTimestamp() < 0 || !Double.isFinite(getResultTimestamp())){
          return Double.NaN;
      }

      if(result.getStaleness() < 0 || !Double.isFinite(result.getStaleness())){
          return Double.NaN;
      }

      return result.getStaleness();

    }




    @Override
    public void periodic() {
        super.periodic();
        updateRobotOrientation();
        result = limelight.getLatestResult();
    }
}



