package com.motionease.overlay;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.motionease.core.motion.MotionState;
import com.motionease.overlay.particle.ParticleSystem;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J(\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0014J\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0018"}, d2 = {"Lcom/motionease/overlay/MotionOverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "particleSystem", "Lcom/motionease/overlay/particle/ParticleSystem;", "getParticleSystem", "()Lcom/motionease/overlay/particle/ParticleSystem;", "setParticleSystem", "(Lcom/motionease/overlay/particle/ParticleSystem;)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "", "h", "oldw", "oldh", "updateMotion", "state", "Lcom/motionease/core/motion/MotionState;", "app_release"})
public final class MotionOverlayView extends android.view.View {
    @org.jetbrains.annotations.Nullable()
    private com.motionease.overlay.particle.ParticleSystem particleSystem;
    
    public MotionOverlayView(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super(null);
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.motionease.overlay.particle.ParticleSystem getParticleSystem() {
        return null;
    }
    
    public final void setParticleSystem(@org.jetbrains.annotations.Nullable()
    com.motionease.overlay.particle.ParticleSystem p0) {
    }
    
    @java.lang.Override()
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
    }
    
    public final void updateMotion(@org.jetbrains.annotations.NotNull()
    com.motionease.core.motion.MotionState state) {
    }
    
    @java.lang.Override()
    protected void onDraw(@org.jetbrains.annotations.NotNull()
    android.graphics.Canvas canvas) {
    }
}