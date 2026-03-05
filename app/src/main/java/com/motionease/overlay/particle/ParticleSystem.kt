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

    var particleCount = 12
    var shape = ParticleShape.CIRCLE
    var palette = ColorPalette.PASTEL
    var opacity = 0.8f
    var size = 12f

    fun initialize(width: Int, height: Int) {
        particles.clear()
        repeat(particleCount) {
            particles.add(Particle.random(width, height, size))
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
            val hexColor = colors[i % colors.size]
            val baseColor = Color.parseColor(hexColor)
            val alpha = (opacity * 255).toInt()
            paint.color = Color.argb(alpha, Color.red(baseColor), Color.green(baseColor), Color.blue(baseColor))
            paint.style = Paint.Style.FILL
            canvas.drawCircle(p.x, p.y, size, paint)
        }
    }
}
