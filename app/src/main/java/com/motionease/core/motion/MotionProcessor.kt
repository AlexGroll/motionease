package com.motionease.core.motion

import com.motionease.core.filter.LowPassFilter
import com.motionease.core.profile.VehicleProfile
import javax.inject.Inject

class MotionProcessor @Inject constructor() {

    private val filter = LowPassFilter()

    // inertia: 0.0 = risposta immediata, 1.0 = risposta molto lenta e fluida
    private var velocityX = 0f
    private var velocityY = 0f

    fun process(
        raw: FloatArray,
        profile: VehicleProfile,
        intensity: Float,
        inertia: Float = 0.5f
    ): MotionState {
        val filtered = filter.filter(raw)

        val x = filtered[0]
        val y = filtered[1]

        val magnitude = Math.sqrt((x * x + y * y).toDouble()).toFloat()
        if (magnitude < profile.threshold) {
            // Smorzamento graduale anche quando fermo
            velocityX *= inertia
            velocityY *= inertia
            return MotionState(
                offsetX = velocityX,
                offsetY = velocityY,
                isActive = kotlin.math.abs(velocityX) > 0.01f || kotlin.math.abs(velocityY) > 0.01f
            )
        }

        // Target: direzione opposta all'accelerazione
        val targetX = -x * profile.gainLateral * intensity
        val targetY = -y * profile.gainLongitudinal * intensity

        // Interpolazione con inerzia: piu' alto = piu' pigro/fluido
        velocityX = velocityX * inertia + targetX * (1f - inertia)
        velocityY = velocityY * inertia + targetY * (1f - inertia)

        val maxOffset = 40f
        return MotionState(
            offsetX = velocityX.coerceIn(-maxOffset, maxOffset),
            offsetY = velocityY.coerceIn(-maxOffset, maxOffset),
            intensity = intensity,
            isActive = true
        )
    }

    fun reset() {
        filter.reset()
        velocityX = 0f
        velocityY = 0f
    }
}
