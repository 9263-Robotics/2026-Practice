// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.controller.PIDController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class ExampleSubsystem extends SubsystemBase {
public TalonFX motor;
double setpoint1 = 0.0;
double setpoint2 = 0.0;
SparkMax deviceone = new SparkMax(1, MotorType.kBrushless);
SparkMax devicetwo = new SparkMax(1, MotorType.kBrushless);
PIDController PID = new PIDController(0.1, 0.0, 0.0);
  /** Creates a new ExampleSubsystem. */
  public ExampleSubsystem() {
  
   motor = new TalonFX(1);
   motor.set(0.15);

    Shuffleboard.getTab(getName()).addFloat("test float", () -> {
      float a = 0.1f;
      float b = 2.3f;
      return a*b;
    });
    Shuffleboard.getTab(getName()).addFloat("Hey this is Sarah", () -> { 
      float a = 3.14f;
      float b = 2.73f;
      return a/b;
    });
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
           motor.set(0.12);
          
        },
        () -> {
          motor.set(0);

        } );
        
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
 

  @Override
  public void periodic() {
    PID.setSetpoint(setpoint1);
    deviceone.set(PID.calculate(deviceone.getEncoder().getPosition())); 
    PID.setSetpoint(setpoint2);
    devicetwo.set(PID.calculate(devicetwo.getEncoder().getPosition())); 
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
