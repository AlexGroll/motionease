package com.motionease.core.motion

import com.motionease.core.filter.LowPassFilter
import com.motionease.core.profile.VehicleProfile
import javax.inject.Inject

class MotionProcessor @Inject constructor() {

    private val filter = LowPassFilter()

    fun process(
        raw: FloatArray,
        profile: VehicleProfile,
        intensity: Float
    ): MotionState {
        val filtered = filter.filter(raw)

        val x = filtered[0]
        val y = filtered[1]
        val z = filtered[2]

        // Sotto soglia -> nessun movimento (dead zone)
        val magnitude = Math.sqrt((x * x + y * y + z * z).toDouble()).toFloat()
        if (magnitude < profile.threshold) {
            return MotionState(isActive = false)
        }

        // Mapping: particelle si muovono in direzione OPPOSTA all'accelerazione
        val offsetX = -x * profile.gainLateral * intensity
        val offsetY = -y * profile.gainLongitudinal * intensity

        // Clamp output
        val maxOffset = 40f
        return MotionState(
            offsetX = offsetX.coerceIn(-maxOffset, maxOffset),
            offsetY = offsetY.coerceIn(-maxOffset, maxOffset),
            intensity = intensity,
            isActive = true
        )
    }

    fun reset() = filter.reset()
}
