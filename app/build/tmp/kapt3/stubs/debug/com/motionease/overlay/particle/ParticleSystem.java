package com.motionease.overlay.particle;

import com.motionease.core.motion.MotionState;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J.\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004J\b\u0010\'\u001a\u00020\u001aH\u0002J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0)J\u0016\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rJ\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020/R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u00a8\u00060"}, d2 = {"Lcom/motionease/overlay/particle/ParticleSystem;", "", "()V", "baseOpacity", "", "getBaseOpacity", "()F", "setBaseOpacity", "(F)V", "baseSize", "getBaseSize", "setBaseSize", "count", "", "getCount", "()I", "setCount", "(I)V", "palette", "Lcom/motionease/overlay/particle/ColorPalette;", "getPalette", "()Lcom/motionease/overlay/particle/ColorPalette;", "setPalette", "(Lcom/motionease/overlay/particle/ColorPalette;)V", "particles", "", "Lcom/motionease/overlay/particle/Particle;", "screenHeight", "screenWidth", "shape", "Lcom/motionease/overlay/particle/ParticleShape;", "getShape", "()Lcom/motionease/overlay/particle/ParticleShape;", "setShape", "(Lcom/motionease/overlay/particle/ParticleShape;)V", "applySettings", "", "opacity", "size", "createParticle", "getParticles", "", "init", "width", "height", "update", "motionState", "Lcom/motionease/core/motion/MotionState;", "app_debug"})
public final class ParticleSystem {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.motionease.overlay.particle.Particle> particles = null;
    private float screenWidth = 1080.0F;
    private float screenHeight = 1920.0F;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.overlay.particle.ParticleShape shape = com.motionease.overlay.particle.ParticleShape.CIRCLE;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.overlay.particle.ColorPalette palette = com.motionease.overlay.particle.ColorPalette.PASTEL;
    private int count = 12;
    private float baseOpacity = 0.15F;
    private float baseSize = 6.0F;
    
    @javax.inject.Inject()
    public ParticleSystem() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.motionease.overlay.particle.ParticleShape getShape() {
        return null;
    }
    
    public final void setShape(@org.jetbrains.annotations.NotNull()
    com.motionease.overlay.particle.ParticleShape p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.motionease.overlay.particle.ColorPalette getPalette() {
        return null;
    }
    
    public final void setPalette(@org.jetbrains.annotations.NotNull()
    com.motionease.overlay.particle.ColorPalette p0) {
    }
    
    public final int getCount() {
        return 0;
    }
    
    public final void setCount(int p0) {
    }
    
    public final float getBaseOpacity() {
        return 0.0F;
    }
    
    public final void setBaseOpacity(float p0) {
    }
    
    public final float getBaseSize() {
        return 0.0F;
    }
    
    public final void setBaseSize(float p0) {
    }
    
    public final void init(int width, int height) {
    }
    
    private final com.motionease.overlay.particle.Particle createParticle() {
        return null;
    }
    
    public final void update(@org.jetbrains.annotations.NotNull()
    com.motionease.core.motion.MotionState motionState) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.motionease.overlay.particle.Particle> getParticles() {
        return null;
    }
    
    public final void applySettings(@org.jetbrains.annotations.NotNull()
    com.motionease.overlay.particle.ParticleShape shape, @org.jetbrains.annotations.NotNull()
    com.motionease.overlay.particle.ColorPalette palette, int count, float opacity, float size) {
    }
}