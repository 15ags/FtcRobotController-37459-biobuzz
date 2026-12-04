package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import com.pedropathing.follower.Follower
import com.pedropathing.follower.ManualDrive
import com.pedropathing.ivy.Command
import com.pedropathing.math.Pose
import com.qualcomm.robotcore.hardware.Gamepad
import com.sun.tools.javac.jvm.Target
import dev.nextftc.robot.Mechanism
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

class Chasis : Mechanism {
    lateinit var follower: Follower

    var isAuto = false;

    var isFieldCentric = true;
    var gamepad: Gamepad? = null

    override val defaultCommand: Command
        get() {
            if (!isAuto && gamepad != null && ::follower.isInitialized) {
                return infinite {
                    if (isFieldCentric) {
                        val powers = ManualDrive.fieldCentric(
                            -gamepad!!.left_stick_y.toDouble(),
                            -gamepad!!.left_stick_x.toDouble(),
                            -gamepad!!.right_stick_x.toDouble(),
                            follower.pose().heading()
                        )
                        follower.manual(powers)

                    } else {
                        follower.manual(
                            -gamepad!!.left_stick_y.toDouble(),
                            -gamepad!!.left_stick_x.toDouble(),
                            -gamepad!!.right_stick_x.toDouble(),
                        )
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

    fun getTurretAngle(target: Pose): Double {
        val dx = target.x() - follower.pose().x()
        val dy = target.y() - follower.pose().y()
        val bearing = atan2(dy, dx)
        val raw = bearing - follower.pose().heading()
        val relative = atan2(sin(raw), cos(raw))
        return relative
    }
}
