package com.motionease.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.motionease.R;
import com.motionease.databinding.ActivitySettingsBinding;
import com.motionease.overlay.OverlayService;
import com.motionease.overlay.particle.ColorPalette;
import com.motionease.overlay.particle.ParticleShape;
import dagger.hilt.android.AndroidEntryPoint;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\fH\u0002J.\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0002J.\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0002J\u0012\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020\u001bH\u0016J\b\u0010$\u001a\u00020\fH\u0002J\b\u0010%\u001a\u00020\fH\u0002J\b\u0010&\u001a\u00020\fH\u0002J\b\u0010\'\u001a\u00020\fH\u0002J\b\u0010(\u001a\u00020\fH\u0002J\b\u0010)\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/motionease/ui/SettingsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/motionease/databinding/ActivitySettingsBinding;", "prefs", "Landroid/content/SharedPreferences;", "selectedPalette", "Lcom/motionease/overlay/particle/ColorPalette;", "selectedShape", "Lcom/motionease/overlay/particle/ParticleShape;", "buildGrid", "", "container", "Landroid/widget/LinearLayout;", "count", "", "builder", "Lkotlin/Function1;", "dp", "v", "loadPreferences", "makePaletteButton", "palette", "label", "", "isSelected", "", "onClick", "Lkotlin/Function0;", "makeShapeButton", "iconRes", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "savePreferences", "sendLiveUpdate", "setupPaletteSelector", "setupShapeSelector", "setupSliders", "updateLabels", "app_debug"})
public final class SettingsActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.motionease.databinding.ActivitySettingsBinding binding;
    private android.content.SharedPreferences prefs;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.overlay.particle.ParticleShape selectedShape = com.motionease.overlay.particle.ParticleShape.CIRCLE;
    @org.jetbrains.annotations.NotNull()
    private com.motionease.overlay.particle.ColorPalette selectedPalette = com.motionease.overlay.particle.ColorPalette.PASTEL;
    
    public SettingsActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void loadPreferences() {
    }
    
    private final void updateLabels() {
    }
    
    private final void savePreferences() {
    }
    
    private final void sendLiveUpdate() {
    }
    
    private final int dp(int v) {
        return 0;
    }
    
    private final android.widget.LinearLayout makeShapeButton(int iconRes, java.lang.String label, boolean isSelected, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
        return null;
    }
    
    private final android.widget.LinearLayout makePaletteButton(com.motionease.overlay.particle.ColorPalette palette, java.lang.String label, boolean isSelected, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
        return null;
    }
    
    private final void buildGrid(android.widget.LinearLayout container, int count, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends android.widget.LinearLayout> builder) {
    }
    
    private final void setupShapeSelector() {
    }
    
    private final void setupPaletteSelector() {
    }
    
    private final void setupSliders() {
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
}