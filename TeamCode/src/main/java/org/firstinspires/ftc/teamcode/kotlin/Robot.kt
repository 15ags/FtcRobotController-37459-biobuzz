package org.firstinspires.ftc.teamcode.kotlin

import dev.nextftc.robot.Mechanism
import dev.nextftc.robot.NextRobot
import org.firstinspires.ftc.teamcode.kotlin.mechanisms.Chasis
import org.firstinspires.ftc.teamcode.kotlin.mechanisms.Outtake

class Robot: NextRobot {
    val chasis = Chasis()

    val outtake = Outtake()

    override val mechanisms = setOf(chasis, outtake)
}