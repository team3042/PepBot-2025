// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.MecanumDrive;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

/**
 * This is a demo program showing how to use Mecanum control with the
 * MecanumDrive class.
 */
public class Robot extends TimedRobot {

  private final MecanumDrive m_robotDrive;
  private final Joystick m_stick;

  /** Called once at the beginning of the robot program. */
  public Robot() {
    SparkMax frontLeft = new SparkMax(Constants.MotorIDs.frontLeftMotorID, MotorType.kBrushless);
    SparkMax rearLeft = new SparkMax(Constants.MotorIDs.rearLeftMotorID, MotorType.kBrushless);
    SparkMax frontRight = new SparkMax(Constants.MotorIDs.frontRightMotorID, MotorType.kBrushless);
    SparkMax rearRight = new SparkMax(Constants.MotorIDs.rearRightMotorID, MotorType.kBrushless);

    // Invert the right side motors.
    // You may need to change or remove this to match your robot.
    // frontRight.setInverted(true);
    // rearRight.setInverted(true);

    m_robotDrive = new MecanumDrive(frontLeft::set, rearLeft::set, frontRight::set, rearRight::set);

    m_stick = new Joystick(Constants.kJoystickChannel);

    SendableRegistry.addChild(m_robotDrive, frontLeft);
    SendableRegistry.addChild(m_robotDrive, rearLeft);
    SendableRegistry.addChild(m_robotDrive, frontRight);
    SendableRegistry.addChild(m_robotDrive, rearRight);
  }

  @Override
  public void teleopPeriodic() {
    // Use the joystick Y axis for forward movement, X axis for lateral
    // movement, and Z axis for rotation.
    m_robotDrive.driveCartesian(-m_stick.getY(), -m_stick.getX(), -m_stick.getZ());
  }
}
