package org.firstinspires.ftc.teamcode.nextFTC.Subystems;

import static dev.nextftc.units.Units.DegreesPerSecond;
import static dev.nextftc.units.Units.Radians;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;

import dev.nextftc.control.feedback.PIDCoefficients;
import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

@Config
public class NectarLauncher implements Mechanism {
    public static double P = 0.00000004;
    public static double I = 0;
    public static double D = 0;
    public static double S = 0.04;
    public static double V = 0.00033;
    public static double A = 0;

    public static double targetVelocity = 1600;
    public static double targetVelocity1 = -900;
    public NextMotor nectarLauncher = new NextMotor(RobotController.expansionHub(), 1, Radians.of(2 * Math.PI / 537.7));

    public Command go() {
        return instant(() -> {
            nectarLauncher.getVelocityConstants().setKP(P);
            nectarLauncher.getVelocityConstants().setKI(I);
            nectarLauncher.getVelocityConstants().setKD(D);
            nectarLauncher.getVelocityConstants().setKV(V);
            nectarLauncher.getVelocityConstants().setKS(S);
            nectarLauncher.getVelocityConstants().setKA(A);

            nectarLauncher.setVelocitySetpoint(
                    DegreesPerSecond.of(targetVelocity)
            );
        });
    }
    public Command go1() {
        return instant(() -> {
            nectarLauncher.getVelocityConstants().setKP(P);
            nectarLauncher.getVelocityConstants().setKI(I);
            nectarLauncher.getVelocityConstants().setKD(D);

            nectarLauncher.setVelocitySetpoint(
                    DegreesPerSecond.of(targetVelocity1)
            );
        });
    }

    public Command stop() {return instant(() -> nectarLauncher.setThrottle(0));}


    public PIDCoefficients getPID() {
        return new PIDCoefficients(P, I, D);
    }

    @Override
    public void periodic() {
        nectarLauncher.update();
    }
}
