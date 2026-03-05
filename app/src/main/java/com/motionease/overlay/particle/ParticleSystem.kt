package com.motionease.overlay.particle

import com.motionease.core.motion.MotionState
import javax.inject.Inject

class ParticleSystem @Inject constructor() {
    private val particles = mutableListOf<Particle>()
    private var screenWidth = 1080f
    private var screenHeight = 1920f

    var shape: ParticleShape = ParticleShape.CIRCLE
    var palette: ColorPalette = ColorPalette.PASTEL
    var count: Int = 12
    var baseOpacity: Float = 0.15f
    var baseSize: Float = 6f

    fun init(width: Int, height: Int) {
        screenWidth = width.toFloat()
        screenHeight = height.toFloat()
        particles.clear()
        repeat(count) { particles.add(createParticle()) }
    }

    private fun createParticle(): Particle {
        val color = palette.colors.random()
        return Particle(
            x = (Math.random() * screenWidth).toFloat(),
            y = (Math.random() * screenHeight).toFloat(),
            size = baseSize + (Math.random() * 4).toFloat(),
            opacity = baseOpacity,
            color = color,
            shape = shape,
            rotation = (Math.random() * 360).toFloat()
        )
    }

    fun update(motionState: MotionState) {
        particles.forEach { p ->
            if (motionState.isActive) {
                p.velocityX = p.velocityX * 0.85f + motionState.offsetX * 0.15f
                p.velocityY = p.velocityY * 0.85f + motionState.offsetY * 0.15f
            } else {
                p.velocityX *= 0.9f
                p.velocityY *= 0.9f
            }
            p.x += p.velocityX
            p.y += p.velocityY
            p.rotation += 1.5f

            // Wrap around screen edges
            if (p.x < -50f) p.x = screenWidth + 50f
            if (p.x > screenWidth + 50f) p.x = -50f
            if (p.y < -50f) p.y = screenHeight + 50f
            if (p.y > screenHeight + 50f) p.y = -50f
        }
    }

    fun getParticles(): List<Particle> = particles

    fun applySettings(shape: ParticleShape, palette: ColorPalette, count: Int, opacity: Float, size: Float) {
        this.shape = shape
        this.palette = palette
        this.count = count
        this.baseOpacity = opacity
        this.baseSize = size
        particles.clear()
        repeat(count) { particles.add(createParticle()) }
    }
}
