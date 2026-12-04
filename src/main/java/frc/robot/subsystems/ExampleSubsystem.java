// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.networktables.FloatPublisher;
import org.wpilib.networktables.NetworkTable;
import org.wpilib.networktables.NetworkTableInstance;

public class ExampleSubsystem extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
  TalonFX motor;
  public ExampleSubsystem() {
    NetworkTableInstance inst = NetworkTableInstance.getDefault();
    NetworkTable table = inst.getTable("Eye decay");
    FloatPublisher testPub = table.getFloatTopic("test float").publish();

    float a = 0.1f;
    float b = 2.3f;
    testPub.set(a*b);
    // Shuffleboard.getTab(getName()).addFloat("test float", () -> {
    //   float a = 0.1f;
    //   float b = 2.3f;
    //   return a*b;
    // });
    motor = new TalonFX(14, null);
  }

  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    //note: these commands aren't actually running since they're not being returned
    //      they are just here for reference
    // run(() -> {
    //   // runs repeatedly, like execute()
    // });

    // runEnd(() -> {
    //   // runs repeatedly, like execute()
    // }, () -> {
    //   // runs when the command ends, like end()
    // });

    // startEnd(() -> {
    //   // Runs once, like initialize()
    // }, () -> {
    //   // Runs when the command ends, like end()
    // });

    // startRun(() -> {
    //   // Runs once, like initialize()
    // }, () -> {
    //   // Runs repeatedly, like execute()
    // });

    // runOnce(() -> {
    //   // runs once, like initialize()
    // });
  
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          motor.setThrottle(0.2);
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    motor.setThrottle(0.1);
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
