package com.motionease.ui;

import com.google.android.gms.ads.MobileAds;
import com.motionease.ads.AppOpenAdManager;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.motionease.databinding.ActivityMainBinding;
import com.motionease.core.profile.VehicleType;
import com.motionease.overlay.OverlayService;
import android.content.Context;
import com.motionease.util.LocaleHelper;
import dagger.hilt.android.AndroidEntryPoint;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0012\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\b\u0010 \u001a\u00020\u0011H\u0002J\b\u0010!\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/motionease/ui/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "appOpenAdManager", "Lcom/motionease/ads/AppOpenAdManager;", "binding", "Lcom/motionease/databinding/ActivityMainBinding;", "overlayActive", "", "prefs", "Landroid/content/SharedPreferences;", "presets", "", "Lcom/motionease/core/profile/VehicleType;", "Lcom/motionease/ui/VehiclePreset;", "selectedVehicle", "applyPreset", "", "type", "attachBaseContext", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "sendInertiaUpdate", "value", "", "sendIntensityUpdate", "sendVehicleUpdate", "setupSliders", "setupSwitch", "setupVehicleSelector", "updateChipSelection", "app_release"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull()
    private final com.motionease.ads.AppOpenAdManager appOpenAdManager = null;
    private com.motionease.databinding.ActivityMainBinding binding;
    private android.content.SharedPreferences prefs;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.core.profile.VehicleType selectedVehicle = com.motionease.core.profile.VehicleType.CAR;
    private boolean overlayActive = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<com.motionease.core.profile.VehicleType, com.motionease.ui.VehiclePreset> presets = null;
    
    public MainActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void attachBaseContext(@org.jetbrains.annotations.NotNull()
    android.content.Context newBase) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupVehicleSelector() {
    }
    
    private final void applyPreset(com.motionease.core.profile.VehicleType type) {
    }
    
    private final void updateChipSelection() {
    }
    
    private final void setupSliders() {
    }
    
    private final void setupSwitch() {
    }
    
    private final void sendVehicleUpdate(com.motionease.core.profile.VehicleType type) {
    }
    
    private final void sendIntensityUpdate(float value) {
    }
    
    private final void sendInertiaUpdate(float value) {
    }
}