package com.motionease.core.filter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/motionease/core/filter/KalmanFilter;", "", "processNoise", "", "measurementNoise", "(FF)V", "errorCovariance", "", "estimate", "filter", "measurement", "reset", "", "app_release"})
public final class KalmanFilter {
    private final float processNoise = 0.0F;
    private final float measurementNoise = 0.0F;
    @org.jetbrains.annotations.NotNull()
    private float[] estimate;
    @org.jetbrains.annotations.NotNull()
    private float[] errorCovariance;
    
    public KalmanFilter(float processNoise, float measurementNoise) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final float[] filter(@org.jetbrains.annotations.NotNull()
    float[] measurement) {
        return null;
    }
    
    public final void reset() {
    }
    
    public KalmanFilter() {
        super();
    }
}