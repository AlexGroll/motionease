package com.motionease.overlay.particle

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import kotlin.math.cos
import kotlin.math.sin

object ParticleRenderer {

    fun draw(canvas: Canvas, paint: Paint, p: Particle, shape: ParticleShape, size: Float) {
        when (shape) {
            ParticleShape.CIRCLE   -> canvas.drawCircle(p.x, p.y, size, paint)
            ParticleShape.STAR     -> drawStar(canvas, paint, p.x, p.y, size)
            ParticleShape.HEART    -> drawHeart(canvas, paint, p.x, p.y, size)
            ParticleShape.WAVE     -> drawWave(canvas, paint, p.x, p.y, size)
            ParticleShape.SNOWFLAKE -> drawSnowflake(canvas, paint, p.x, p.y, size)
            ParticleShape.TRIANGLE -> drawTriangle(canvas, paint, p.x, p.y, size)
        }
    }

    private fun drawStar(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val path = Path()
        val outerR = size
        val innerR = size * 0.4f
        for (i in 0..9) {
            val angle = (Math.PI * i / 5 - Math.PI / 2).toFloat()
            val r = if (i % 2 == 0) outerR else innerR
            val x = cx + r * cos(angle)
            val y = cy + r * sin(angle)
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        canvas.drawPath(path, paint)
    }

    private fun drawHeart(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val s = size * 0.9f
        val path = Path()
        // Heart drawn symmetrically around cx, cy
        path.moveTo(cx, cy + s * 0.4f)
        // Left curve
        path.cubicTo(
            cx - s * 0.1f, cy,
            cx - s * 0.9f, cy - s * 0.2f,
            cx - s * 0.5f, cy - s * 0.7f
        )
        // Top left arc
        path.cubicTo(
            cx - s * 0.1f, cy - s * 1.1f,
            cx + s * 0.3f, cy - s * 1.0f,
            cx, cy - s * 0.5f
        )
        // Top right arc
        path.cubicTo(
            cx - s * 0.3f, cy - s * 1.0f,
            cx + s * 0.1f, cy - s * 1.1f,
            cx + s * 0.5f, cy - s * 0.7f
        )
        // Right curve
        path.cubicTo(
            cx + s * 0.9f, cy - s * 0.2f,
            cx + s * 0.1f, cy,
            cx, cy + s * 0.4f
        )
        path.close()
        canvas.drawPath(path, paint)
    }

    private fun drawWave(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val strokePaint = Paint(paint).apply {
            style = Paint.Style.STROKE
            strokeWidth = size * 0.35f
            strokeCap = Paint.Cap.ROUND
        }
        val path = Path()
        val w = size * 2.5f
        path.moveTo(cx - w / 2, cy)
        path.cubicTo(
            cx - w / 4, cy - size,
            cx,         cy + size,
            cx + w / 4, cy
        )
        path.cubicTo(
            cx + w / 3, cy - size * 0.5f,
            cx + w / 2.5f, cy - size * 0.2f,
            cx + w / 2, cy - size * 0.1f
        )
        canvas.drawPath(path, strokePaint)
    }

    private fun drawSnowflake(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val strokePaint = Paint(paint).apply {
            style = Paint.Style.STROKE
            strokeWidth = size * 0.25f
            strokeCap = Paint.Cap.ROUND
        }
        for (i in 0..2) {
            val angle = (Math.PI * i / 3).toFloat()
            canvas.drawLine(
                cx + size * cos(angle), cy + size * sin(angle),
                cx - size * cos(angle), cy - size * sin(angle),
                strokePaint
            )
            // Small branches
            val branchAngle1 = angle + (Math.PI / 6).toFloat()
            val branchAngle2 = angle - (Math.PI / 6).toFloat()
            val branchStart = size * 0.5f
            val branchLen = size * 0.3f
            for (sign in listOf(1f, -1f)) {
                val bx = cx + branchStart * cos(angle) * sign
                val by = cy + branchStart * sin(angle) * sign
                canvas.drawLine(bx, by, bx + branchLen * cos(branchAngle1) * sign, by + branchLen * sin(branchAngle1) * sign, strokePaint)
                canvas.drawLine(bx, by, bx + branchLen * cos(branchAngle2) * sign, by + branchLen * sin(branchAngle2) * sign, strokePaint)
            }
        }
    }

    private fun drawTriangle(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        val path = Path()
        path.moveTo(cx, cy - size)
        path.lineTo(cx + size * 0.866f, cy + size * 0.5f)
        path.lineTo(cx - size * 0.866f, cy + size * 0.5f)
        path.close()
        canvas.drawPath(path, paint)
    }
}
