package org.firstinspires.ftc.teamcode.kotlin.opmodes.auto

import com.pedropathing.api.Paths
import com.pedropathing.api.PoseFactory
import com.pedropathing.ivy.Scheduler
import com.pedropathing.ivy.groups.Groups.sequential
import com.pedropathing.paths.Path
import dev.nextftc.robot.opmode.NextAutonomous
import com.pedropathing.ivy.pedro.PedroCommands.follow
import dev.nextftc.robot.opmode.NextOpMode
import org.firstinspires.ftc.teamcode.kotlin.Robot
import org.firstinspires.ftc.teamcode.pedro.Constants

@NextAutonomous(name = "Pedro Auto 1", preselectTeleop = "Next Teleop")
class TestAuto1(val robot: Robot) : NextOpMode(robot) {

    private val poseFactory = PoseFactory.degrees()
    private val start = poseFactory.of(56.0, 8.0, 90.0)
    private val path1 = poseFactory.of(12.0, 72.0, 0.0)
    private val path1Control1 = poseFactory.of(12.4658, 23.3857, 0.0)
    private val point2Start = poseFactory.of(12.0, 72.0, 0.0)
    private val point2 = poseFactory.of(70.7586, 128.0, -90.0)
    private val point2Control1 = poseFactory.of(11.8052, 130.1949, 0.0)
    private val point3Start = poseFactory.of(70.7586, 128.0, -90.0)
    private val point3 = poseFactory.of(128.0, 72.0, 180.0)
    private val point3Control1 = poseFactory.of(129.4635, 129.5605, 0.0)
    private val point4Start = poseFactory.of(128.0, 72.0, 180.0)
    private val point4 = poseFactory.of(56.0, 8.0, 90.0)
    private val point4Control1 = poseFactory.of(132.2208, 8.742, 0.0)
    init {
        Scheduler.reset()
        robot.chasis.isAuto = true
        robot.chasis.follower = Constants.create(hardwareMap)
    }

    fun path1(): Path = Paths.curve(start, path1Control1, path1).linear(start, path1)

    fun path2(): Path = Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2)

    fun path3(): Path = Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3)

    fun path4(): Path = Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4)

    override fun start() {
        robot.chasis.follower.setPose(start)
        robot.chasis.follower.update()

        sequential(
            follow(robot.chasis.follower, path1()),
            follow(robot.chasis.follower, path2()),
            follow(robot.chasis.follower, path3()),
            follow(robot.chasis.follower, path4()),
        ).schedule()
    }
}