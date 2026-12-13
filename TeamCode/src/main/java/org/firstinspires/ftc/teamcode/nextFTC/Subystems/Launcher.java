package org.firstinspires.ftc.teamcode.nextFTC.Subystems;

import static dev.nextftc.units.Units.DegreesPerSecond;
import static dev.nextftc.units.Units.Radians;
import static dev.nextftc.units.Units.Volts;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;

import dev.nextftc.control.feedback.PIDCoefficients;
import dev.nextftc.control.feedback.PIDController;
import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

@Config
public class Launcher implements Mechanism {
    public static double P = 0.00000004;
    public static double I = 0;
    public static double D = 0;
    public static double S = 0.04;
    public static double V = 0.00039;
    public static double A = 0;

    public static double targetVelocity = -1500;
    public static double targetVelocity1 = -1600;
    public NextMotor launcher = new NextMotor(RobotController.expansionHub(), 2, Radians.of(2 * Math.PI / 537.7));

    public Command go() {
        return infinite(() -> {
                launcher.getVelocityConstants().setKP(P);
                launcher.getVelocityConstants().setKI(I);
                launcher.getVelocityConstants().setKD(D);
                launcher.getVelocityConstants().setKV(V);
                launcher.getVelocityConstants().setKS(S);
                launcher.getVelocityConstants().setKA(A);

            launcher.setVelocitySetpoint(
                    DegreesPerSecond.of(targetVelocity)
            );
        });
    }
    public Command go1() {
        return infinite(() -> {
            launcher.getVelocityConstants().setKP(P);
            launcher.getVelocityConstants().setKI(I);
            launcher.getVelocityConstants().setKD(D);
            launcher.getVelocityConstants().setKV(V);
            launcher.getVelocityConstants().setKS(S);
            launcher.getVelocityConstants().setKA(A);

            launcher.setVelocitySetpoint(
                    DegreesPerSecond.of(targetVelocity)
            );
        });
    }

    public Command stop() {return instant(() -> launcher.setThrottle(0));}


    public PIDCoefficients getPID() {
        return new PIDCoefficients(P, I, D);
    }

    @Override
    public void periodic() {
        launcher.update();
    }
}
