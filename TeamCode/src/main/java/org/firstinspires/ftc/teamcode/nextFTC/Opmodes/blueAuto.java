package org.firstinspires.ftc.teamcode.nextFTC.Opmodes;
import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;

import com.pedropathing.ivy.pedro.PedroCommands;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;


import org.firstinspires.ftc.teamcode.nextFTC.MyRobot;
import org.firstinspires.ftc.teamcode.pedro.Constants;


import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.opmode.BulkReadHook;
import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;


@NextAutonomous(name = "blueAuto")
public class blueAuto extends NextOpMode {
    public blueAuto(MyRobot robot) {
        super(robot);
        this.robot = robot;
        this.follower = robot.pedro.follower();
        robot.pedro.follower().setPose(start);
    }
    private final Follower follower;
    private final MyRobot robot;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    // Poses
    private final Pose start = poseFactory.of(85, 133, 0);
    private final Pose shoot = poseFactory.of(85, 109, 0);
    private final Pose preparePickup = poseFactory.of(118, 133, 0);
    private final Pose pickup = poseFactory.of(131, 133, 0);

    private final Pose startCurveToShoot = poseFactory.of(126.2454, 130.7577, 0);
    private final Pose startCurveToShootEnd = poseFactory.of(81, 40, 180);
    private final Pose startCurveToShootPoint = poseFactory.of(105, 3, 0);
    private final Pose pickup2StartPoint = poseFactory.of(82.8899, 15.4142, 180);
    private final Pose pickup2Start = poseFactory.of(83.8899, 25.4142, 180);
    private final Pose pickup2End = poseFactory.of(127.1604, 98, 0);
    private final Pose pickup2Point1 = poseFactory.of(117.5984, 45.3261, 0);
    private final Pose pickup2Point2 = poseFactory.of(107.5984, 95.3261, 0);

    private final Pose backToShoot = poseFactory.of(127.1604, 94.2148, 0);
    private final Pose backToShootEnd = poseFactory.of(127.89, 39.41, 270);

    public Path path1() {
        return Paths.line(start, shoot).linear(start, shoot);

    }
    public Path path53() {
        return Paths.line(shoot, preparePickup).linear(shoot, preparePickup);

    }

    public Path path2() {
        return Paths.line(preparePickup, pickup).constant(pickup);

    }

    public Path path3() {
        return Paths.curve(startCurveToShoot, startCurveToShootPoint, startCurveToShootEnd).linear(startCurveToShoot, startCurveToShootEnd);
    }
    public Path path98() {
        return Paths.line(startCurveToShootEnd, pickup2Start).constant(pickup2Start);
    }

    public Path path4() {
        return Paths.through(pickup2Start, pickup2Point1,pickup2Point2,pickup2End).linear(pickup2StartPoint, pickup2End);
    }

    public Path path5() {
        return Paths.line(backToShoot, backToShootEnd).constant(backToShoot);
    }
    private Command autoRoutine(){
        return parallel(
                waitMs(100),
                robot.launcher.go1(),
                sequential(
                        follow(follower, path1()),
                        waitMs(2000),
                        robot.flapper.open(),
                        waitMs(1000),
                        robot.intake.goSlow(),
                        robot.motor.go(),
                        waitMs(3000),

                        parallel(
                                follow(follower, path53()),
                                robot.flapper.close()


                        ),
                        robot.intake.go(),
                        follow(follower,path2().with(Constants.foresightConfig.maxPathSpeed.at(0.2))),
                        follow(follower, path3()),
                        waitMs(2000),
                        robot.flapper.open(),
                        waitMs(1000),
                        robot.intake.goSlow(),
                        robot.motor.go(),
                        waitMs(3000),
                        parallel(
                                follow(follower, path4()),
                                sequential(
                                        waitMs(1000),
                                        robot.pollen.open()
                                ),
                                robot.flapper.close(),
                                robot.intake.go(),
                                robot.motor.go()

                        ),

                        waitMs(2000),
                        parallel(
                                follow(follower, path5()),
                                robot.pollen.close()
                        )
                )
        );
    }


    @Override
    public void start() {
        autoRoutine().schedule();
    }

    @Override
    public void periodic() {
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading",
                Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
    }
}
