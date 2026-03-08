package com.motionease.overlay.particle
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ParticleSystem @Inject constructor() {
    private val particles = mutableListOf<Particle>()
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var screenW = 0
    private var screenH = 0

    var particleCount = 12
    var shape = ParticleShape.CIRCLE
    var palette = ColorPalette.PASTEL
    var opacity = 0.8f
    var size = 12f

    fun initialize(width: Int, height: Int) {
        screenW = width
        screenH = height
        rebuildParticles()
    }

    fun updateCount(count: Int) {
        particleCount = count
        if (screenW > 0 && screenH > 0) rebuildParticles()
    }

    fun updateSize(newSize: Float) {
        size = newSize
        if (screenW > 0 && screenH > 0) rebuildParticles()
    }

    private fun rebuildParticles() {
        particles.clear()
        repeat(particleCount) {
            particles.add(Particle.random(screenW, screenH, size))
        }
    }

    fun update(motionX: Float, motionY: Float) {
        particles.forEach { p ->
            p.x += motionX * 3f + p.vx
            p.y += motionY * 3f + p.vy
            if (p.x < 0) p.x += p.screenW
            if (p.x > p.screenW) p.x -= p.screenW
            if (p.y < 0) p.y += p.screenH
            if (p.y > p.screenH) p.y -= p.screenH
        }
    }

    fun draw(canvas: Canvas) {
        val colors = palette.colors
        particles.forEachIndexed { i, p ->
            val baseColor = colors[i % colors.size]
            val alpha = (opacity * 255).toInt()
            paint.color = Color.argb(alpha, Color.red(baseColor), Color.green(baseColor), Color.blue(baseColor))
            paint.style = Paint.Style.FILL
            ParticleRenderer.draw(canvas, paint, p, shape, size)
        }
    }
}