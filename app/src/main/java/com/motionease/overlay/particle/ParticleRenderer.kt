package com.motionease.overlay.particle

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path

object ParticleRenderer {

    fun draw(canvas: Canvas, paint: Paint, p: Particle, shape: ParticleShape, size: Float) {
        when (shape) {
            ParticleShape.CIRCLE -> canvas.drawCircle(p.x, p.y, size, paint)
            ParticleShape.STAR -> drawStar(canvas, paint, p.x, p.y, size)
            ParticleShape.HEART -> drawHeart(canvas, paint, p.x, p.y, size)
            ParticleShape.TRIANGLE -> drawTriangle(canvas, paint, p.x, p.y, size)
            ParticleShape.SNOWFLAKE -> canvas.drawCircle(p.x, p.y, size * 0.5f, paint)
            ParticleShape.WAVE -> canvas.drawCircle(p.x, p.y, size * 0.7f, paint)
        }
    }

    private fun drawStar(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val path = Path()
        val outerR = size
        val innerR = size * 0.4f
        for (i in 0..9) {
            val angle = Math.PI * i / 5 - Math.PI / 2
            val r = if (i % 2 == 0) outerR else innerR
            val x = cx + (r * Math.cos(angle)).toFloat()
            val y = cy + (r * Math.sin(angle)).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        canvas.drawPath(path, paint)
    }

    private fun drawHeart(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val path = Path()
        path.moveTo(cx, cy + size * 0.3f)
        path.cubicTo(cx - size, cy - size * 0.5f, cx - size * 1.5f, cy + size * 0.5f, cx, cy + size)
        path.cubicTo(cx + size * 1.5f, cy + size * 0.5f, cx + size, cy - size * 0.5f, cx, cy + size * 0.3f)
        path.close()
        canvas.drawPath(path, paint)
    }

    private fun drawTriangle(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val path = Path()
        path.moveTo(cx, cy - size)
        path.lineTo(cx + size, cy + size)
        path.lineTo(cx - size, cy + size)
        path.close()
        canvas.drawPath(path, paint)
    }
}
