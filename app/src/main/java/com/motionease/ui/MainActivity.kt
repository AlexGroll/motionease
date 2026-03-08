package com.motionease.ui

import com.google.android.gms.ads.MobileAds
import com.motionease.ads.AppOpenAdManager

import android.app.AlertDialog
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.motionease.databinding.ActivityMainBinding
import com.motionease.core.profile.VehicleType
import com.motionease.overlay.OverlayService
import android.content.Context
import com.motionease.util.LocaleHelper
import dagger.hilt.android.AndroidEntryPoint

data class VehiclePreset(
    val intensity: Int,
    val inertia: Int,
    val label: String,
    val description: String
)

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val appOpenAdManager = AppOpenAdManager()

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: SharedPreferences
    private var selectedVehicle = VehicleType.CAR
    private var overlayActive = false

    private val presets = mapOf(
        VehicleType.CAR      to VehiclePreset(75, 30, "Auto",  "Reattivo per curve e frenate"),
        VehicleType.TRAIN    to VehiclePreset(45, 75, "Treno", "Fluido per oscillazioni lente"),
        VehicleType.BUS      to VehiclePreset(60, 45, "Bus",   "Bilanciato per stop frequenti"),
        VehicleType.SHIP     to VehiclePreset(80, 90, "Nave",  "Molto fluido per onde lente"),
        VehicleType.AIRPLANE to VehiclePreset(30, 65, "Aereo", "Leggero per turbolenze")
    )

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.applyLocale(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this)
        appOpenAdManager.loadAd(this)
        appOpenAdManager.showAdIfAvailable(this) {}
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefs = getSharedPreferences("motionease_settings", MODE_PRIVATE)
        setupVehicleSelector()
        setupSliders()
        setupSwitch()
        applyPreset(VehicleType.CAR)

        binding.btnSettings.setOnClickListener {
            if (!overlayActive) {
                AlertDialog.Builder(this)
                    .setTitle("Overlay non attivo")
                    .setMessage("Per personalizzare le particelle devi prima attivare l'overlay dalla schermata principale.")
                    .setPositiveButton("Attiva ora") { _, _ ->
                        binding.switchOverlay.isChecked = true
                    }
                    .setNegativeButton("Annulla", null)
                    .show()
            } else {
                startActivity(Intent(this, SettingsActivity::class.java))
            }
        }
    }

    private fun setupVehicleSelector() {
        val vehicles = listOf(
            VehicleType.CAR      to "Auto",
            VehicleType.TRAIN    to "Treno",
            VehicleType.BUS      to "Bus",
            VehicleType.SHIP     to "Nave",
            VehicleType.AIRPLANE to "Aereo"
        )
        vehicles.forEach { (type, label) ->
            val btn = android.widget.Button(this).apply {
                text = label
                setTextColor(android.graphics.Color.WHITE)
                textSize = 13f
                background = if (type == selectedVehicle)
                    resources.getDrawable(com.motionease.R.drawable.bg_chip_selected, theme)
                else
                    resources.getDrawable(com.motionease.R.drawable.bg_chip_normal, theme)
                setPadding(40, 24, 40, 24)
                setOnClickListener {
                    selectedVehicle = type
                    updateChipSelection()
                    applyPreset(type)
                    if (overlayActive) sendVehicleUpdate(type)
                }
                tag = type
            }
            binding.vehicleSelector.addView(btn, android.view.ViewGroup.LayoutParams(
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            ))
        }
    }

    private fun applyPreset(type: VehicleType) {
        val preset = presets[type] ?: return
        binding.seekIntensity.progress = preset.intensity
        binding.seekInertia.progress = preset.inertia
        binding.tvIntensity.text = "${preset.intensity}%"
        binding.tvInertia.text = when {
            preset.inertia < 33 -> "Immediato"
            preset.inertia < 66 -> "Bilanciato"
            else -> "Fluido"
        }
        if (overlayActive) {
            sendIntensityUpdate(preset.intensity / 100f)
            sendInertiaUpdate(preset.inertia / 100f)
            sendVehicleUpdate(type)
        }
    }

    private fun updateChipSelection() {
        for (i in 0 until binding.vehicleSelector.childCount) {
            val btn = binding.vehicleSelector.getChildAt(i) as android.widget.Button
            val type = btn.tag as VehicleType
            btn.background = if (type == selectedVehicle)
                resources.getDrawable(com.motionease.R.drawable.bg_chip_selected, theme)
            else
                resources.getDrawable(com.motionease.R.drawable.bg_chip_normal, theme)
        }
    }

    private fun setupSliders() {
        binding.seekIntensity.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                binding.tvIntensity.text = "$progress%"
                if (fromUser && overlayActive) sendIntensityUpdate(progress / 100f)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
        binding.seekInertia.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                binding.tvInertia.text = when {
                    progress < 33 -> "Immediato"
                    progress < 66 -> "Bilanciato"
                    else -> "Fluido"
                }
                if (fromUser && overlayActive) sendInertiaUpdate(progress / 100f)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
    }

    private fun setupSwitch() {
        binding.switchOverlay.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                if (!Settings.canDrawOverlays(this)) {
                    Toast.makeText(this, "Dai il permesso overlay nelle impostazioni", Toast.LENGTH_LONG).show()
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
                    binding.switchOverlay.isChecked = false
                } else {
                    overlayActive = true
                    startService(Intent(this, OverlayService::class.java))
                    applyPreset(selectedVehicle)
                }
            } else {
                overlayActive = false
                startService(Intent(this, OverlayService::class.java).apply {
                    action = OverlayService.ACTION_STOP
                })
            }
        }
    }

    private fun sendVehicleUpdate(type: VehicleType) {
        startService(Intent(this, OverlayService::class.java).apply {
            action = OverlayService.ACTION_UPDATE_PROFILE
            putExtra(OverlayService.EXTRA_VEHICLE_TYPE, type)
        })
    }

    private fun sendIntensityUpdate(value: Float) {
        startService(Intent(this, OverlayService::class.java).apply {
            action = OverlayService.ACTION_UPDATE_INTENSITY
            putExtra(OverlayService.EXTRA_INTENSITY, value)
        })
    }

    private fun sendInertiaUpdate(value: Float) {
        startService(Intent(this, OverlayService::class.java).apply {
            action = OverlayService.ACTION_UPDATE_INERTIA
            putExtra(OverlayService.EXTRA_INERTIA, value)
        })
    }
}