package com.motionease.overlay.particle

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path

class ParticleRenderer {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    fun draw(canvas: Canvas, particle: Particle) {
        paint.color = particle.color
        paint.alpha = (particle.opacity * 255).toInt()

        canvas.save()
        canvas.translate(particle.x, particle.y)
        canvas.rotate(particle.rotation)

        when (particle.shape) {
            ParticleShape.CIRCLE    -> drawCircle(canvas, particle.size)
            ParticleShape.STAR      -> drawStar(canvas, particle.size)
            ParticleShape.HEART     -> drawHeart(canvas, particle.size)
            ParticleShape.WAVE      -> drawWave(canvas, particle.size)
            ParticleShape.SNOWFLAKE -> drawSnowflake(canvas, particle.size)
            ParticleShape.TRIANGLE  -> drawTriangle(canvas, particle.size)
        }

        canvas.restore()
    }

    private fun drawCircle(canvas: Canvas, size: Float) {
        canvas.drawCircle(0f, 0f, size, paint)
    }

    private fun drawTriangle(canvas: Canvas, size: Float) {
        val path = Path().apply {
            moveTo(0f, -size)
            lineTo(size, size)
            lineTo(-size, size)
            close()
        }
        canvas.drawPath(path, paint)
    }

    private fun drawStar(canvas: Canvas, size: Float) {
        val path = Path()
        val outerR = size
        val innerR = size * 0.4f
        val points = 5
        for (i in 0 until points * 2) {
            val angle = Math.PI * i / points - Math.PI / 2
            val r = if (i % 2 == 0) outerR else innerR
            val x = (r * Math.cos(angle)).toFloat()
            val y = (r * Math.sin(angle)).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        canvas.drawPath(path, paint)
    }

    private fun drawHeart(canvas: Canvas, size: Float) {
        val path = Path().apply {
            val s = size * 0.8f
            moveTo(0f, s * 0.4f)
            cubicTo(-s * 1.2f, -s * 0.4f, -s * 1.2f, -s, 0f, -s * 0.3f)
            cubicTo(s * 1.2f, -s, s * 1.2f, -s * 0.4f, 0f, s * 0.4f)
            close()
        }
        canvas.drawPath(path, paint)
    }

    private fun drawWave(canvas: Canvas, size: Float) {
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = size * 0.4f
        val path = Path().apply {
            moveTo(-size * 2, 0f)
            quadTo(-size, -size, 0f, 0f)
            quadTo(size, size, size * 2, 0f)
        }
        canvas.drawPath(path, paint)
        paint.style = Paint.Style.FILL
    }

    private fun drawSnowflake(canvas: Canvas, size: Float) {
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = size * 0.25f
        for (i in 0 until 6) {
            canvas.save()
            canvas.rotate(i * 60f)
            canvas.drawLine(0f, -size, 0f, size, paint)
            canvas.drawLine(-size * 0.4f, -size * 0.5f, 0f, -size * 0.7f, paint)
            canvas.drawLine(size * 0.4f, -size * 0.5f, 0f, -size * 0.7f, paint)
            canvas.restore()
        }
        paint.style = Paint.Style.FILL
    }
}
