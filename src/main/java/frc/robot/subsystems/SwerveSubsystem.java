package frc.robot.subsystems;

import java.io.File;
import java.util.function.Supplier;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.config.PIDConstants;
import com.pathplanner.lib.config.RobotConfig;
import com.pathplanner.lib.controllers.PPHolonomicDriveController;

import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.kinematics.ChassisVelocities;
import org.wpilib.driverstation.MatchState;
import org.wpilib.driverstation.Alliance;
import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;

import swervelib.commands2.SwerveParser;

// import frc.robot.subsystems.Vision;
import yams.commands2.swerve.SwerveDrive;
import yams.core.telemetry.enums.TelemetryVerbosity;
import yams.commands2.config.SwerveDriveConfig;

public class SwerveSubsystem extends SubsystemBase {


    private final SwerveDrive swerveDrive;
    // private final Vision m_vision = new Vision();

    public SwerveSubsystem(File directory){


        // Set Telemetry Verbosity (might want lower for comps as it can slow things down if it's too high, but for testing we don't care)
        try
        {
            SwerveDriveConfig cfg = new SwerveDriveConfig()
                        .withGyroAngularVelocityScaleFactor(0.1)
                        .withTelemetry("swerve", TelemetryVerbosity.HIGH);
            swerveDrive = SwerveParser.createSwerveDrive(directory, cfg);
        // Alternative method if you don't want to supply the conversion factor via JSON files.
        // swerveDrive = new SwerveParser(directory).createSwerveDrive(maximumSpeed, angleConversionFactor, driveConversionFactor);
        } catch (Exception e)
        {
        throw new RuntimeException(e);
        }

        // swerveDrive.setHeadingCorrection(false); // Heading correction should only be used while controlling the robot via angle.
        //swerveDrive.setCosineCompensator(!SwerveDriveTelemetry.isSimulation); // Disables cosine compensation for simulations since it causes discrepancies not seen in real life.
        // swerveDrive.setAngularVelocityCompensation(true,
        //                                        true,
        //                                        0.1); //Correct for skew that gets worse as angular velocity increases. Start with a coefficient of 0.1.
        
        setUpPathplanner();
    }

    public SwerveDrive getSwerveDrive() {
        return swerveDrive;
    }

    // Methods for actually moving the motors, gets the velocity from the swerve input streams
    public void driveFieldOriented(ChassisVelocities velcocity) {
        swerveDrive.setFieldRelativeChassisSpeeds(velcocity.div(10));
    }

    // A command that just runs the function above
    public Command driveFieldOriented(Supplier<ChassisVelocities> Velocity){
        return run(()-> {
        swerveDrive.setFieldRelativeChassisSpeeds(Velocity.get());
        });
    }

    

    public void zeroGyroWithAlliance(){
        if (MatchState.getAlliance().get() == Alliance.RED){
            swerveDrive.zeroOdometryHeading();

            swerveDrive.resetOdometry(new Pose2d(swerveDrive.getPose().getTranslation(), Rotation2d.fromDegrees(180)));
        }

        else {
            swerveDrive.zeroOdometryHeading();
        }
    }



    // command for zeroing the gyro, it needs disabling and re-enabling to start moving again after calling, might want to look into that
    public Command zeroGyro() {
        return run( () -> {
        zeroGyroWithAlliance();
        });
    }

    public Command resetRotatio() {
        return run( () -> {
            resetRotation();
        });
    }

    public void resetRotation() {
        if (MatchState.getAlliance().get() == Alliance.RED){

            swerveDrive.resetOdometry(new Pose2d(swerveDrive.getPose().getTranslation(), Rotation2d.fromDegrees(180)));
        }

        else {
            swerveDrive.resetOdometry(new Pose2d(swerveDrive.getPose().getTranslation(), Rotation2d.fromDegrees(0)));
        }
    }
    
    @Override
    public void periodic() {

    }

    public void setUpPathplanner() {
        RobotConfig config;

        try {
            config = RobotConfig.fromGUISettings();

            final boolean enableFeedforward = true;

            // Configure AutoBuilder last
            AutoBuilder.configure(
                swerveDrive::getPose, // Robot pose supplier

                swerveDrive::resetOdometry, // Method to reset odometry (will be called if your auto has a starting pose)

                swerveDrive::getRobotRelativeSpeed, // ChassisVelocities supplier. MUST BE ROBOT RELATIVE

                (speedsRobotRelative, moduleFeedForwards) -> { // Method that will drive the robot given ROBOT RELATIVE ChassisVelocities. Also optionally outputs individual module feedforwards
                    if (enableFeedforward) {
                    swerveDrive.setRobotRelativeChassisSpeeds(speedsRobotRelative, moduleFeedForwards.linearForces());
                    } else {
                        swerveDrive.setRobotRelativeChassisSpeeds(speedsRobotRelative);
                    }
                },
                new PPHolonomicDriveController( // PPHolonomicController is the built in path following controller for holonomic drive trains
                    new PIDConstants(5.0, 0.0, 0.0), // Translation PID constants
                    new PIDConstants(5.0, 0.0, 0.0) // Rotation PID constants
                ),
                config, // The robot configuration
                () -> {
                // Boolean supplier that controls when the path will be mirrored for the red alliance
                // This will flip the path being followed to the red side of the field.
                // THE ORIGIN WILL REMAIN ON THE BLUE SIDE

                var alliance = MatchState.getAlliance();
                if (alliance.isPresent()) {
                    return alliance.get() == Alliance.RED;
                }
                return false;
                },
                this // Reference to this subsystem to set requirements
            );
            
        } catch (Exception e){
             e.printStackTrace();
        }

        
    }


     
}
