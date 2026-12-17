// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.math.controller.PIDController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.math.controller.PIDController;


public class ExampleSubsystem extends SubsystemBase {
  TalonFX motor14;
  SparkMax motor1Max;
  PIDController 
  /** Creates a new ExampleSubsystem. */
  public ExampleSubsystem() {
     
      motor14 = new TalonFX(14);
    Shuffleboard.getTab(getName()).addFloat("test float", () -> {
      float a = 0.1f;
      float b = 2.3f;
      return a*b;
    });
    Shuffleboard.getTab(getName()).addFloat("hi its vaibhavi", () -> {
      float a = 3.14f;
      float b = 4.1112f;
      return a*b;
    });

    SparkMax motor1Max = new SparkMax(1, MotorType.kBrushless);
    motor1Max.set(0.1);
    motor1Max.getEncoder().getPosition();

    double setpoint = 0.0;
    PIDController PID = new PIDController(0.1, 0.0, 0.0);
  }


  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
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
    motor14.set (0.25);
    PID.setSetpoint(setpoint);
    motor.set(PID.calculate(motor.getEncoder().getPosition()));
  }


  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
