package com.motionease.overlay

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View
import com.motionease.core.motion.MotionState
import com.motionease.overlay.particle.ParticleSystem

class MotionOverlayView(context: Context) : View(context) {

    var particleSystem: ParticleSystem? = null
    private var motionX = 0f
    private var motionY = 0f

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        particleSystem?.initialize(w, h)
    }

    fun updateMotion(state: MotionState) {
        motionX = state.offsetX * 15f
        motionY = state.offsetY * 15f
        particleSystem?.update(motionX, motionY)
        postInvalidateOnAnimation()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        particleSystem?.draw(canvas)
    }
}
