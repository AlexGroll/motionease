package com.motionease.core.motion

data class MotionState(
    val offsetX: Float = 0f,
    val offsetY: Float = 0f,
    val intensity: Float = 1f,
    val isActive: Boolean = false
)
