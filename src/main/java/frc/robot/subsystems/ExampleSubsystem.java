// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class ExampleSubsystem extends SubsystemBase {
  public TalonFX motor;
  public final float mspeed = 0.3f;
  /** Creates a new ExampleSubsystem. */
  public ExampleSubsystem() {
    Shuffleboard.getTab(getName()).addFloat("Motor Speed", () -> {
      return mspeed;
    });
Shuffleboard.getTab(getName()).addFloat("Sparkmax motor position", () -> {
      motor.getEncoder().getPosition()
    });
    motor = new TalonFX(14);
      SparkMax motor1 = new SparkMax(1,MotorType.kBrushless);
      }
  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runEnd(
        () -> {
          motor.set(0.6);
        },
        
        () -> {
          motor.set(0.3);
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
    motor.set(mspeed);
    motor1.set(0.1);
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
