package com.motionease.overlay

import android.content.Context
import android.graphics.Canvas
import android.graphics.PixelFormat
import android.view.View
import com.motionease.core.motion.MotionState
import com.motionease.overlay.particle.ParticleRenderer
import com.motionease.overlay.particle.ParticleSystem

class MotionOverlayView(context: Context) : View(context) {

    private val particleSystem = ParticleSystem()
    private val renderer = ParticleRenderer()
    private var motionState = MotionState()

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        particleSystem.init(w, h)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        particleSystem.update(motionState)
        particleSystem.getParticles().forEach { renderer.draw(canvas, it) }
        postInvalidateOnAnimation()
    }

    fun updateMotion(state: MotionState) {
        motionState = state
    }

    fun getParticleSystem() = particleSystem
}
