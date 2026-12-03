package org.firstinspires.ftc.teamcode.nextFTC.Opmodes;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;
import com.acmerobotics.dashboard.FtcDashboard;

import org.firstinspires.ftc.teamcode.nextFTC.MyRobot;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.Launcher;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.NectarLauncher;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "Teleop")
public class MyTeleop extends NextOpMode {
    private final MyRobot robot;
    CommandGamepad driver2 = new CommandGamepad(gamepad1);
    CommandGamepad driver = new CommandGamepad(gamepad2);


    public MyTeleop(MyRobot robot) {
        super(robot);
        this.robot = robot;
    }

    @Override
    public void start() {
        robot.drivetrain.startDrive(gamepad1);

    }
    @Override
    public void periodic() {
        driver.dpadLeft().whileTrue(robot.intake.outtake()).whileTrue(robot.motor.outtake()).onFalse(robot.intake.stop().with(robot.motor.stop()));
        driver.x().onTrue(robot.pollen.open()).onFalse(robot.pollen.close());
        driver.a().whileTrue(robot.flapper.open()).whileTrue(robot.nectarFlapper.open()).onFalse(robot.flapper.close()).onFalse(robot.nectarFlapper.close());
        driver.dpadUp().whileTrue(robot.lift.up()).onFalse(robot.lift.stop());
        driver.dpadDown().whileTrue(robot.lift.down()).onFalse(robot.lift.stop());
        driver.rightBumper().whileTrue(robot.motor.go()).onFalse(robot.motor.stop());
        driver.rightTrigger().isOver(0.3).whileTrue(robot.intake.go()).onFalse(robot.intake.stop());
        driver.leftBumper().whileTrue(robot.launcher.go()).onFalse(robot.launcher.stop());
        driver.leftBumper().whileTrue(robot.nectarLauncher.go()).onFalse(robot.nectarLauncher.stop());


        FtcDashboard.getInstance().getTelemetry().addData("Target Velocity", Launcher.targetVelocity / 100.0);
        FtcDashboard.getInstance().getTelemetry().addData("Actual Velocity", robot.launcher.launcher.getEncoderVelocity());
        FtcDashboard.getInstance().getTelemetry().addData("n Target Velocity", NectarLauncher.targetVelocity / 100.0);
        FtcDashboard.getInstance().getTelemetry().addData("n Actual Velocity", robot.nectarLauncher.nectarLauncher.getEncoderVelocity());
        telemetry.addData("Target velo", Launcher.targetVelocity / 100.0);
        telemetry.addData("Actual Velocity", robot.launcher.launcher.getEncoderVelocity());
        telemetry.update();
        FtcDashboard.getInstance().getTelemetry().update();

    }
}

