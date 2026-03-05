package com.motionease.overlay.particle

data class Particle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    val screenW: Float,
    val screenH: Float
) {
    companion object {
        fun random(w: Int, h: Int, size: Float) = Particle(
            x = (0..w).random().toFloat(),
            y = (0..h).random().toFloat(),
            vx = ((-3)..3).random().toFloat() * 0.3f,
            vy = ((-3)..3).random().toFloat() * 0.3f,
            screenW = w.toFloat(),
            screenH = h.toFloat()
        )
    }
}
