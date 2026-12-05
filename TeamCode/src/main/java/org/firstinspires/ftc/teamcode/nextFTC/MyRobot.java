package org.firstinspires.ftc.teamcode.nextFTC;

import org.firstinspires.ftc.teamcode.nextFTC.Opmodes.Drivetrain;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.Flapper;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.Intake;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.Launcher;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.Lift;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.Motor;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.NectarFlapper;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.NectarLauncher;
import org.firstinspires.ftc.teamcode.nextFTC.Subystems.Pollen;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import dev.nextftc.v2.pedro.PedroMechanism;

public class MyRobot implements NextRobot {
    public PedroMechanism pedro = new PedroMechanism(Constants::create);
    public Drivetrain drivetrain = new Drivetrain();
    public Flapper flapper = new Flapper();
    public NectarFlapper nectarFlapper = new NectarFlapper();
    public Motor motor = new Motor();
    public Launcher launcher = new Launcher();
    public Intake intake = new Intake();
    public Pollen pollen = new Pollen();
    public Lift lift = new Lift();
    public NectarLauncher nectarLauncher = new NectarLauncher();





    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(pedro,flapper, motor,launcher,intake, drivetrain,pollen,lift,nectarLauncher,nectarFlapper);
    }

}

