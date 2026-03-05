package com.motionease.overlay;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PixelFormat;
import android.view.View;
import com.motionease.core.motion.MotionState;
import com.motionease.overlay.particle.ParticleRenderer;
import com.motionease.overlay.particle.ParticleSystem;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J(\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0014J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/motionease/overlay/MotionOverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "motionState", "Lcom/motionease/core/motion/MotionState;", "particleSystem", "Lcom/motionease/overlay/particle/ParticleSystem;", "renderer", "Lcom/motionease/overlay/particle/ParticleRenderer;", "getParticleSystem", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "", "h", "oldw", "oldh", "updateMotion", "state", "app_debug"})
public final class MotionOverlayView extends android.view.View {
    @org.jetbrains.annotations.NotNull()
    private final com.motionease.overlay.particle.ParticleSystem particleSystem = null;
    @org.jetbrains.annotations.NotNull()
    private final com.motionease.overlay.particle.ParticleRenderer renderer = null;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.core.motion.MotionState motionState;
    
    public MotionOverlayView(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super(null);
    }
    
    @java.lang.Override()
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
    }
    
    @java.lang.Override()
    protected void onDraw(@org.jetbrains.annotations.NotNull()
    android.graphics.Canvas canvas) {
    }
    
    public final void updateMotion(@org.jetbrains.annotations.NotNull()
    com.motionease.core.motion.MotionState state) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.motionease.overlay.particle.ParticleSystem getParticleSystem() {
        return null;
    }
}