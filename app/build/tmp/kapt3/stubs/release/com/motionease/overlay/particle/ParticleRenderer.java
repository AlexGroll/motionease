package com.motionease.overlay.particle;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ0\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J0\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J0\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J0\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J0\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002\u00a8\u0006\u0016"}, d2 = {"Lcom/motionease/overlay/particle/ParticleRenderer;", "", "()V", "draw", "", "canvas", "Landroid/graphics/Canvas;", "paint", "Landroid/graphics/Paint;", "p", "Lcom/motionease/overlay/particle/Particle;", "shape", "Lcom/motionease/overlay/particle/ParticleShape;", "size", "", "drawHeart", "cx", "cy", "drawSnowflake", "drawStar", "drawTriangle", "drawWave", "app_release"})
public final class ParticleRenderer {
    @org.jetbrains.annotations.NotNull()
    public static final com.motionease.overlay.particle.ParticleRenderer INSTANCE = null;
    
    private ParticleRenderer() {
        super();
    }
    
    public final void draw(@org.jetbrains.annotations.NotNull()
    android.graphics.Canvas canvas, @org.jetbrains.annotations.NotNull()
    android.graphics.Paint paint, @org.jetbrains.annotations.NotNull()
    com.motionease.overlay.particle.Particle p, @org.jetbrains.annotations.NotNull()
    com.motionease.overlay.particle.ParticleShape shape, float size) {
    }
    
    private final void drawStar(android.graphics.Canvas canvas, android.graphics.Paint paint, float cx, float cy, float size) {
    }
    
    private final void drawHeart(android.graphics.Canvas canvas, android.graphics.Paint paint, float cx, float cy, float size) {
    }
    
    private final void drawWave(android.graphics.Canvas canvas, android.graphics.Paint paint, float cx, float cy, float size) {
    }
    
    private final void drawSnowflake(android.graphics.Canvas canvas, android.graphics.Paint paint, float cx, float cy, float size) {
    }
    
    private final void drawTriangle(android.graphics.Canvas canvas, android.graphics.Paint paint, float cx, float cy, float size) {
    }
}