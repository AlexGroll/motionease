package com.motionease.overlay

import android.content.Context
import android.graphics.Canvas
import android.view.View
import com.motionease.core.motion.MotionState
import com.motionease.overlay.particle.ParticleSystem

class MotionOverlayView(context: Context) : View(context) {

    var particleSystem: ParticleSystem? = null

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        particleSystem?.initialize(w, h)
    }

    fun updateMotion(state: MotionState) {
        particleSystem?.update(state.offsetX * 15f, state.offsetY * 15f)
        postInvalidateOnAnimation()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        particleSystem?.draw(canvas)
    }
}
