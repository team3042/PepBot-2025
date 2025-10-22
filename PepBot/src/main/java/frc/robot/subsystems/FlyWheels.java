// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class FlyWheels extends SubsystemBase {
  /** Creates a new FlyWheels. */

  private final SparkMax leftFlyWheelMotor;

  public FlyWheels() {

    leftFlyWheelMotor = new SparkMax(Constants.MotorIDs.leftFlyWheelMotorID, MotorType.kBrushless);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void runFlyWheels(double volts) {

    // TODO: check voltage limit

    if (volts > 0) {
      volts = Math.min(volts, Constants.voltageLimit);
    } else if (volts < 0) {
      volts = Math.max(volts, -Constants.voltageLimit);
    }
    leftFlyWheelMotor.setVoltage(volts);

  }
}
