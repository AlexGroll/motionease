package com.motionease.overlay;

import com.motionease.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import com.motionease.core.motion.MotionProcessor;
import com.motionease.core.profile.VehicleProfile;
import com.motionease.core.profile.VehicleType;
import com.motionease.core.sensor.SensorReader;
import com.motionease.overlay.particle.ColorPalette;
import com.motionease.overlay.particle.ParticleShape;
import com.motionease.overlay.particle.ParticleSystem;
import dagger.hilt.android.AndroidEntryPoint;
import kotlinx.coroutines.*;
import javax.inject.Inject;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0002J\u0014\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020#H\u0016J\b\u0010*\u001a\u00020#H\u0016J\"\u0010+\u001a\u00020,2\b\u0010\'\u001a\u0004\u0018\u00010(2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0016J\b\u0010/\u001a\u00020#H\u0002J\b\u00100\u001a\u00020#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2 = {"Lcom/motionease/overlay/OverlayService;", "Landroid/app/Service;", "()V", "currentProfile", "Lcom/motionease/core/profile/VehicleProfile;", "inertia", "", "intensity", "motionProcessor", "Lcom/motionease/core/motion/MotionProcessor;", "getMotionProcessor", "()Lcom/motionease/core/motion/MotionProcessor;", "setMotionProcessor", "(Lcom/motionease/core/motion/MotionProcessor;)V", "overlayView", "Lcom/motionease/overlay/MotionOverlayView;", "particleSystem", "Lcom/motionease/overlay/particle/ParticleSystem;", "getParticleSystem", "()Lcom/motionease/overlay/particle/ParticleSystem;", "setParticleSystem", "(Lcom/motionease/overlay/particle/ParticleSystem;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sensorReader", "Lcom/motionease/core/sensor/SensorReader;", "getSensorReader", "()Lcom/motionease/core/sensor/SensorReader;", "setSensorReader", "(Lcom/motionease/core/sensor/SensorReader;)V", "windowManager", "Landroid/view/WindowManager;", "buildNotification", "Landroid/app/Notification;", "createNotificationChannel", "", "loadSavedParticleSettings", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "", "flags", "startId", "setupOverlay", "startSensorCollection", "Companion", "app_release"})
public final class OverlayService extends android.app.Service {
    @javax.inject.Inject()
    public com.motionease.core.sensor.SensorReader sensorReader;
    @javax.inject.Inject()
    public com.motionease.core.motion.MotionProcessor motionProcessor;
    @javax.inject.Inject()
    public com.motionease.overlay.particle.ParticleSystem particleSystem;
    private android.view.WindowManager windowManager;
    private com.motionease.overlay.MotionOverlayView overlayView;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.core.profile.VehicleProfile currentProfile;
    private float intensity = 1.0F;
    private float inertia = 0.5F;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHANNEL_ID = "motionease_overlay";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP = "com.motionease.STOP";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_UPDATE_PROFILE = "com.motionease.UPDATE_PROFILE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_UPDATE_INTENSITY = "com.motionease.UPDATE_INTENSITY";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_UPDATE_INERTIA = "com.motionease.UPDATE_INERTIA";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_UPDATE_PARTICLES = "com.motionease.UPDATE_PARTICLES";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_VEHICLE_TYPE = "vehicle_type";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_INTENSITY = "intensity";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_INERTIA = "inertia";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_SHAPE = "shape";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_PALETTE = "palette";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_OPACITY = "opacity";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_SIZE = "size";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_COUNT = "count";
    @org.jetbrains.annotations.NotNull()
    public static final com.motionease.overlay.OverlayService.Companion Companion = null;
    
    public OverlayService() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.motionease.core.sensor.SensorReader getSensorReader() {
        return null;
    }
    
    public final void setSensorReader(@org.jetbrains.annotations.NotNull()
    com.motionease.core.sensor.SensorReader p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.motionease.core.motion.MotionProcessor getMotionProcessor() {
        return null;
    }
    
    public final void setMotionProcessor(@org.jetbrains.annotations.NotNull()
    com.motionease.core.motion.MotionProcessor p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.motionease.overlay.particle.ParticleSystem getParticleSystem() {
        return null;
    }
    
    public final void setParticleSystem(@org.jetbrains.annotations.NotNull()
    com.motionease.overlay.particle.ParticleSystem p0) {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    private final void loadSavedParticleSettings() {
    }
    
    private final void setupOverlay() {
    }
    
    private final void startSensorCollection() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.os.IBinder onBind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return null;
    }
    
    private final void createNotificationChannel() {
    }
    
    private final android.app.Notification buildNotification() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/motionease/overlay/OverlayService$Companion;", "", "()V", "ACTION_STOP", "", "ACTION_UPDATE_INERTIA", "ACTION_UPDATE_INTENSITY", "ACTION_UPDATE_PARTICLES", "ACTION_UPDATE_PROFILE", "CHANNEL_ID", "EXTRA_COUNT", "EXTRA_INERTIA", "EXTRA_INTENSITY", "EXTRA_OPACITY", "EXTRA_PALETTE", "EXTRA_SHAPE", "EXTRA_SIZE", "EXTRA_VEHICLE_TYPE", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}