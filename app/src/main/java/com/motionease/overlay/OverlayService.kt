package com.motionease.overlay

import com.motionease.R

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.WindowManager
import androidx.core.app.NotificationCompat
import com.motionease.core.motion.MotionProcessor
import com.motionease.core.profile.VehicleProfile
import com.motionease.core.profile.VehicleType
import com.motionease.core.sensor.SensorReader
import com.motionease.overlay.particle.ColorPalette
import com.motionease.overlay.particle.ParticleShape
import com.motionease.overlay.particle.ParticleSystem
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import javax.inject.Inject

@AndroidEntryPoint
class OverlayService : Service() {

    @Inject lateinit var sensorReader: SensorReader
    @Inject lateinit var motionProcessor: MotionProcessor
    @Inject lateinit var particleSystem: ParticleSystem

    private lateinit var windowManager: WindowManager
    private lateinit var overlayView: MotionOverlayView
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    private var currentProfile = VehicleProfile.defaults[VehicleType.CAR]!!
    private var intensity = 1f
    private var inertia = 0.5f

    companion object {
        const val CHANNEL_ID = "motionease_overlay"
        const val ACTION_STOP = "com.motionease.STOP"
        const val ACTION_UPDATE_PROFILE = "com.motionease.UPDATE_PROFILE"
        const val ACTION_UPDATE_INTENSITY = "com.motionease.UPDATE_INTENSITY"
        const val ACTION_UPDATE_INERTIA = "com.motionease.UPDATE_INERTIA"
        const val ACTION_UPDATE_PARTICLES = "com.motionease.UPDATE_PARTICLES"
        const val EXTRA_VEHICLE_TYPE = "vehicle_type"
        const val EXTRA_INTENSITY = "intensity"
        const val EXTRA_INERTIA = "inertia"
        const val EXTRA_SHAPE = "shape"
        const val EXTRA_PALETTE = "palette"
        const val EXTRA_OPACITY = "opacity"
        const val EXTRA_SIZE = "size"
        const val EXTRA_COUNT = "count"
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        startForeground(1, buildNotification())
        loadSavedParticleSettings()
        setupOverlay()
        startSensorCollection()
    }

    private fun loadSavedParticleSettings() {
        val prefs = getSharedPreferences("motionease_settings", Context.MODE_PRIVATE)
        val shapeName = prefs.getString("shape", ParticleShape.CIRCLE.name)
        val paletteName = prefs.getString("palette", ColorPalette.PASTEL.name)
        particleSystem.shape = try { ParticleShape.valueOf(shapeName!!) } catch (e: Exception) { ParticleShape.CIRCLE }
        particleSystem.palette = try { ColorPalette.valueOf(paletteName!!) } catch (e: Exception) { ColorPalette.PASTEL }
        particleSystem.opacity = (prefs.getInt("opacity", 75) + 5) / 100f
        particleSystem.updateSize((prefs.getInt("size", 6) + 4).toFloat())
        particleSystem.updateCount(prefs.getInt("count", 6) + 6)
    }

    private fun setupOverlay() {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        overlayView = MotionOverlayView(this).apply {
            particleSystem = this@OverlayService.particleSystem
        }
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        )
        windowManager.addView(overlayView, params)
    }

    private fun startSensorCollection() {
        scope.launch {
            sensorReader.accelerometerFlow().collect { raw ->
                val state = motionProcessor.process(raw, currentProfile, intensity, inertia)
                overlayView.updateMotion(state)
            }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP -> stopSelf()

            ACTION_UPDATE_PROFILE -> {
                val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    intent.getSerializableExtra(EXTRA_VEHICLE_TYPE, VehicleType::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    intent.getSerializableExtra(EXTRA_VEHICLE_TYPE) as? VehicleType
                }
                type?.let { currentProfile = VehicleProfile.defaults[it]!! }
            }

            ACTION_UPDATE_INTENSITY -> {
                intensity = intent.getFloatExtra(EXTRA_INTENSITY, 1f)
            }

            ACTION_UPDATE_INERTIA -> {
                inertia = intent.getFloatExtra(EXTRA_INERTIA, 0.5f)
            }

            ACTION_UPDATE_PARTICLES -> {
                val shape = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    intent.getSerializableExtra(EXTRA_SHAPE, ParticleShape::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    intent.getSerializableExtra(EXTRA_SHAPE) as? ParticleShape
                }
                val palette = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    intent.getSerializableExtra(EXTRA_PALETTE, ColorPalette::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    intent.getSerializableExtra(EXTRA_PALETTE) as? ColorPalette
                }
                shape?.let { particleSystem.shape = it }
                palette?.let { particleSystem.palette = it }
                particleSystem.opacity = intent.getFloatExtra(EXTRA_OPACITY, 0.8f)
                particleSystem.updateSize(intent.getFloatExtra(EXTRA_SIZE, 12f))
                particleSystem.updateCount(intent.getIntExtra(EXTRA_COUNT, 12))
            }
        }
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
        if (::overlayView.isInitialized) windowManager.removeView(overlayView)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotificationChannel() {
        val channel = NotificationChannel(CHANNEL_ID, "MotionEase Overlay", NotificationManager.IMPORTANCE_LOW)
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    private fun buildNotification(): Notification =
        NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("MotionEase attivo")
            .setContentText("Overlay antichinetosi in esecuzione")
            .setSmallIcon(R.drawable.ic_notification)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
}