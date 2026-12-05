package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import com.bylazar.configurables.annotations.Configurable
import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.hardware.actuators.NextServo
import dev.nextftc.robot.Mechanism
import dev.nextftc.units.Amperes
import dev.nextftc.units.Rotations
import dev.nextftc.units.RotationsPerSecond
import dev.nextftc.units.radians
import dev.nextftc.units.rotationsPerSecond

@Configurable
class Outtake: Mechanism {
    companion object {
        @JvmField var kPShooter = 0.0
        @JvmField var kIShooter = 0.0
        @JvmField var kDShooter = 0.0
        @JvmField var kSShooter = 0.0
        @JvmField var kVShooter = 0.0
        @JvmField var kAShooter = 0.0
        @JvmField var targetRps = 0.0
        @JvmField var targetShootRps = 55.0
        @JvmField var targetFloatRps = 10.0

        @JvmField var hoodAngle = 0.0
    }
    private val motor = NextMotor("shooter",  anglePerCount = (2.0 * Math.PI / (28.0)).radians).apply { direction = NextMotor.Direction.REVERSE }
    private val followerMotor = NextMotor("shooter2", anglePerCount = (2.0 * Math.PI / (28.0)).radians).apply {
        follow(motor)
    }

    private val hoodServo = NextServo(name = "hood")

    override fun periodic() {
        motor.setVelocitySetpoint(targetRps.rotationsPerSecond)
        motor.update()
        setConstants()
    }

    fun shoot() = infinite {
        targetRps = targetShootRps
    }

    fun float() = infinite {
        targetRps = targetFloatRps
    }

    fun testHood() = instant {
        hoodAngle = 0.0
    }

    fun resetHood() = instant {
        hoodAngle = 0.5
    }

    fun stop() = instant {
        targetRps = 0.0
    }

    fun getCurrentSpeed(): Double {
        return motor.encoderVelocity.into(RotationsPerSecond)
    }

    fun getTargetSpeed(): Double {
        return targetRps
    }

    fun setConstants() {
        motor.velocityConstants.apply {
            kP = kPShooter
            kI = kIShooter
            kD = kDShooter
            kS = kSShooter
            kA = kAShooter
            kV = kVShooter
        }
        motor.direction = NextMotor.Direction.REVERSE
        followerMotor.direction = NextMotor.Direction.FORWARD
        hoodServo.position = hoodAngle
    }
}