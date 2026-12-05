package org.firstinspires.ftc.teamcode.kotlin.utilities

import com.pedropathing.math.Pose

enum class Target(val pose: Pose) {
    RED_1(Pose(58.0, 51.0)),
    RED_2(Pose(58.0, 90.0)),
    BLUE_1(Pose(84.0, 51.0)),
    BLUE_2(Pose(84.0, 90.0)),
}
