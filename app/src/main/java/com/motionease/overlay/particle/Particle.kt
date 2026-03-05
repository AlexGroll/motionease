package com.motionease.overlay.particle

data class Particle(
    var x: Float = 0f,
    var y: Float = 0f,
    var size: Float = 6f,
    var opacity: Float = 0.15f,
    var color: Int = 0xFFFFFFFF.toInt(),
    var shape: ParticleShape = ParticleShape.CIRCLE,
    var velocityX: Float = 0f,
    var velocityY: Float = 0f,
    var rotation: Float = 0f
)
