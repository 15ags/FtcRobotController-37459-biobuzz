package org.firstinspires.ftc.teamcode.kotlin.opmodes.teleop

import com.bylazar.telemetry.PanelsTelemetry
import com.pedropathing.math.Pose
import dev.nextftc.robot.opmode.NextOpMode
import dev.nextftc.robot.opmode.NextTeleop
import dev.nextftc.robot.triggers.CommandGamepad
import org.firstinspires.ftc.teamcode.kotlin.Robot
import org.firstinspires.ftc.teamcode.kotlin.utilities.Target
import org.firstinspires.ftc.teamcode.pedro.Constants

@NextTeleop(name = "TeleOp Red")
class TeleopRed(val robot: Robot): NextOpMode(robot) {
    val driver = CommandGamepad(gamepad1)
    val coDriver = CommandGamepad(gamepad2)
    val panelsTelemetry = PanelsTelemetry.telemetry
    val startingPose = Pose(56.0,8.0,90.0)

    init {
        robot.chasis.gamepad = gamepad1
        robot.chasis.isAuto = false
        robot.chasis.target = Target.RED_1
        robot.chasis.follower = Constants.create(hardwareMap)
    }

    override fun start() {
        robot.chasis.follower.setPose(startingPose)
        coDriver.a.whileTrue(robot.outtake.testHood())
        coDriver.a.whileFalse(robot.outtake.resetHood())
    }

    override fun periodic() {
        robot.chasis.target =
            if (robot.chasis.follower.pose().x() < 72.0) Target.RED_1 else Target.RED_2

        panelsTelemetry.addData("shooter target", robot.outtake.getTargetSpeed())
        panelsTelemetry.addData("shooter current", robot.outtake.getCurrentSpeed())
        panelsTelemetry.update()
    }
}
