package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import com.bylazar.configurables.annotations.Configurable
import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.robot.Mechanism
import dev.nextftc.robot.triggers.CommandGamepad
import dev.nextftc.units.RotationsPerSecond
import dev.nextftc.units.radians
import dev.nextftc.units.rotationsPerSecond

@Configurable
class Intake: Mechanism {
    companion object {
        @JvmField var kPIntake = 0.0
        @JvmField var kIIntake = 0.0
        @JvmField var kDIntake = 0.0
        @JvmField var kSIntake = 0.0
        @JvmField var kVIntake = 0.0
        @JvmField var kAIntake = 0.0
        @JvmField var targetRps = 0.0
        @JvmField var targetIntakeRps = 15.0
    }
    private val motor = NextMotor(name = "intake", anglePerCount = (2.0 * Math.PI / (28.0)).radians)

    override fun periodic() {
       setIntakeConstants()
    }

    fun intake(gamepad: CommandGamepad) = infinite {
        targetRps = (targetIntakeRps*gamepad.leftStickY.value)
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

    fun setIntakeConstants() {
        motor.velocityConstants.apply {
            kP = kPIntake
            kI = kIIntake
            kD = kDIntake
            kS = kSIntake
            kA = kAIntake
            kV = kVIntake
        }
        motor.setVelocitySetpoint(targetRps.rotationsPerSecond)
        motor.update()
    }
}