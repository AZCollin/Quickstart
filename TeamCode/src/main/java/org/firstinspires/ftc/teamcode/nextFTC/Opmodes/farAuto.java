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


@NextAutonomous(name = "farAuto")
public class farAuto extends NextOpMode {
    public farAuto(MyRobot robot) {
        super(robot);
        this.robot = robot;
        this.follower = robot.pedro.follower();
        robot.pedro.follower().setPose(start);
    }
    private final Follower follower;
    private final MyRobot robot;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    // Poses
    private final Pose start = poseFactory.of(80, 8, 180);
    private final Pose shoot = poseFactory.of(80, 36, 180);
    private final Pose pickup = poseFactory.of(93, 12, 270);
    private final Pose pickupPoint = poseFactory.of(90, 25, 270);

    private final Pose inTheEnd = poseFactory.of(125, 20, 270);

    public Path path1() {
        return Paths.line(start, shoot).linear(start, shoot);

    }
    public Path path2() {
        return Paths.curve(shoot,pickupPoint, pickup).linear(shoot, pickup);

    }
    public Path path3() {
        return Paths.line(pickup, shoot).linear(pickup, shoot);

    }
    public Path path4() {
        return Paths.line(shoot, inTheEnd).linear(shoot, inTheEnd);

    }



    private Command autoRoutine(){
        return parallel(
                robot.launcher.go1(),
                sequential(
                waitMs(9000),
                follow(follower, path1()),
                waitMs(2000),
                robot.flapper.open(),
                waitMs(1000),
                robot.intake.goSlow(),
                robot.motor.go(),
                waitMs(3000),

                parallel(
                        follow(follower, path2()),
                        robot.flapper.close(),
                        robot.pollen.open(),
                        robot.intake.go(),
                        robot.motor.go()


                ),
                waitMs(2000),
                follow(follower,path3()),
                        robot.intake.stop(),
                        waitMs(2000),
                        robot.flapper.open(),
                        waitMs(1000),
                        robot.intake.goSlow(),
                        robot.motor.go(),
                        waitMs(3000),
                follow(follower,path4()),
                        robot.pollen.close(),
                        robot.intake.stop(),
                        robot.motor.stop()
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
