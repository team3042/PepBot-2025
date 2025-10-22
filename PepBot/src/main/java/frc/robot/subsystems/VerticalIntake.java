// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class VerticalIntake extends SubsystemBase {
  /** Creates a new VerticalIntake. */

  private final SparkMax vertIntakeMotor;

  public VerticalIntake() {

    vertIntakeMotor = new SparkMax(Constants.MotorIDs.verticalIntakeMotorID, MotorType.kBrushless);

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void runIntake(double volts) {

    // TODO: check voltage limit

    if (volts > 0) {
      volts = Math.min(volts, Constants.voltageLimit);
    } else if (volts < 0) {
      volts = Math.max(volts, -Constants.voltageLimit);
    }
    vertIntakeMotor.setVoltage(volts);

  }

  public void stopMotor() {

    vertIntakeMotor.setVoltage(0);

  }
}
