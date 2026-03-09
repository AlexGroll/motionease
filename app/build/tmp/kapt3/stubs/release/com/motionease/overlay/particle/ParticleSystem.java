package com.motionease.overlay.particle;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020(J\u0016\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0012J\b\u0010,\u001a\u00020&H\u0002J\u0016\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004J\u000e\u00100\u001a\u00020&2\u0006\u00101\u001a\u00020\u0012J\u000e\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\b\u00a8\u00064"}, d2 = {"Lcom/motionease/overlay/particle/ParticleSystem;", "", "()V", "opacity", "", "getOpacity", "()F", "setOpacity", "(F)V", "paint", "Landroid/graphics/Paint;", "palette", "Lcom/motionease/overlay/particle/ColorPalette;", "getPalette", "()Lcom/motionease/overlay/particle/ColorPalette;", "setPalette", "(Lcom/motionease/overlay/particle/ColorPalette;)V", "particleCount", "", "getParticleCount", "()I", "setParticleCount", "(I)V", "particles", "", "Lcom/motionease/overlay/particle/Particle;", "screenH", "screenW", "shape", "Lcom/motionease/overlay/particle/ParticleShape;", "getShape", "()Lcom/motionease/overlay/particle/ParticleShape;", "setShape", "(Lcom/motionease/overlay/particle/ParticleShape;)V", "size", "getSize", "setSize", "draw", "", "canvas", "Landroid/graphics/Canvas;", "initialize", "width", "height", "rebuildParticles", "update", "motionX", "motionY", "updateCount", "count", "updateSize", "newSize", "app_release"})
public final class ParticleSystem {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.motionease.overlay.particle.Particle> particles = null;
    @org.jetbrains.annotations.NotNull()
    private final android.graphics.Paint paint = null;
    private int screenW = 0;
    private int screenH = 0;
    private int particleCount = 12;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.overlay.particle.ParticleShape shape = com.motionease.overlay.particle.ParticleShape.CIRCLE;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.overlay.particle.ColorPalette palette = com.motionease.overlay.particle.ColorPalette.PASTEL;
    private float opacity = 0.8F;
    private float size = 12.0F;
    
    @javax.inject.Inject()
    public ParticleSystem() {
        super();
    }
    
    public final int getParticleCount() {
        return 0;
    }
    
    public final void setParticleCount(int p0) {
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
    
    public final float getOpacity() {
        return 0.0F;
    }
    
    public final void setOpacity(float p0) {
    }
    
    public final float getSize() {
        return 0.0F;
    }
    
    public final void setSize(float p0) {
    }
    
    public final void initialize(int width, int height) {
    }
    
    public final void updateCount(int count) {
    }
    
    public final void updateSize(float newSize) {
    }
    
    private final void rebuildParticles() {
    }
    
    public final void update(float motionX, float motionY) {
    }
    
    public final void draw(@org.jetbrains.annotations.NotNull()
    android.graphics.Canvas canvas) {
    }
}