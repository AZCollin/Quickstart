package org.firstinspires.ftc.teamcode.nextFTC.Subystems;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

public class NectarFlapper implements Mechanism {

    NextServo nectarFlapper = new NextServo(RobotController.expansionHub(), 0);

    public Command open() { return instant(() -> nectarFlapper.setPosition(1.0)); }
    public Command close() { return instant(() -> nectarFlapper.setPosition(0.6)); }
}
