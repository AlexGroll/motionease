package com.motionease.core.motion;

import com.motionease.core.filter.LowPassFilter;
import com.motionease.core.profile.VehicleProfile;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/motionease/core/motion/MotionProcessor;", "", "()V", "filter", "Lcom/motionease/core/filter/LowPassFilter;", "velocityX", "", "velocityY", "process", "Lcom/motionease/core/motion/MotionState;", "raw", "", "profile", "Lcom/motionease/core/profile/VehicleProfile;", "intensity", "inertia", "reset", "", "app_release"})
public final class MotionProcessor {
    @org.jetbrains.annotations.NotNull()
    private final com.motionease.core.filter.LowPassFilter filter = null;
    private float velocityX = 0.0F;
    private float velocityY = 0.0F;
    
    @javax.inject.Inject()
    public MotionProcessor() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.motionease.core.motion.MotionState process(@org.jetbrains.annotations.NotNull()
    float[] raw, @org.jetbrains.annotations.NotNull()
    com.motionease.core.profile.VehicleProfile profile, float intensity, float inertia) {
        return null;
    }
    
    public final void reset() {
    }
}