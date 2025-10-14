// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.commands.drivetrain.Drive;
import frc.robot.subsystems.CandyLift;
import frc.robot.subsystems.Drivetrain;

/** Add your docs here. */
public class RobotContainer implements HardwareAdapter {
    public static Drivetrain dt = new Drivetrain();
    public static CandyLift cl = new CandyLift();

    public RobotContainer() {
        configDefaultCommands();
        configButtons();

        // Robot Self Test

    }

    public void configDefaultCommands() {
        dt.setDefaultCommand(new Drive());
    }

    public void configButtons() {
        xbox.a().onTrue(new InstantCommand(() -> {
            cl.ButtonUpPressed();
        }));
        xbox.a().onTrue(new InstantCommand(() -> {
            cl.ButtonUpReleased();
        }));
        xbox.b().onFalse(new InstantCommand(() -> {
            cl.ButtonDownPressed();
        }));
        xbox.b().onTrue(new InstantCommand(() -> {
            cl.ButtonDownReleased();
        }));
    }

    public Command getAutonomousCommand() {
        return new InstantCommand();
    }
}
