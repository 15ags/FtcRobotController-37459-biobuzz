package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import com.pedropathing.controllers.Controller
import com.pedropathing.follower.Follower
import com.pedropathing.follower.ManualDrive
import com.pedropathing.ivy.Command
import com.pedropathing.math.Pose
import com.qualcomm.robotcore.hardware.Gamepad
import dev.nextftc.robot.Mechanism
import org.firstinspires.ftc.teamcode.kotlin.utilities.Target
import kotlin.math.atan2
import kotlin.math.hypot

class Chasis : Mechanism {
    lateinit var follower: Follower

    var isAuto = false;

    var gamepad: Gamepad? = null
    var target: Target? = null

    private val headingController = Controller.proportional(2.1299655283489667)

    override val defaultCommand: Command
        get() {
            if (!isAuto && gamepad != null && ::follower.isInitialized) {
                return infinite {
                    val powers = ManualDrive.fieldCentric(
                        -gamepad!!.left_stick_y.toDouble(),
                        -gamepad!!.left_stick_x.toDouble(),
                        -gamepad!!.right_stick_x.toDouble(),
                        follower.pose().heading()
                    )

                    val target = target
                    if (gamepad!!.x && target != null) {
                        follower.manual(
                            ManualDrive.headingLock(
                                follower,
                                headingController,
                                powers,
                                getTargetHeading(target.pose)
                            )
                        )
                    } else {
                        follower.manual(powers)
                    }
                }
            } else {
                return infinite {}
            }
        }

    override fun periodic() {
        if (!::follower.isInitialized) return
        follower.update()
    }

    fun holdPose(pose: Pose): Command = infinite {
        follower.hold(pose)
    }.setEnd { follower.stop() }

    fun getTargetDistance(target: Pose): Double {
        return hypot(follower.pose().x() - target.x(), follower.pose().y() - target.y())
    }

    fun getTargetHeading(target: Pose): Double {
        val pose = follower.pose()
        return atan2(target.y() - pose.y(), target.x() - pose.x())
    }
}
