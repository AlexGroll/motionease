package com.motionease.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.chip.Chip
import com.motionease.databinding.ActivityMainBinding
import com.motionease.core.profile.VehicleType
import com.motionease.overlay.OverlayService
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var selectedVehicle = VehicleType.CAR

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupVehicleSelector()
        setupSliders()
        setupSwitch()
        binding.btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun setupVehicleSelector() {
        val vehicles = listOf(
            VehicleType.CAR to "🚗 Auto",
            VehicleType.TRAIN to "🚆 Treno",
            VehicleType.BUS to "🚌 Bus",
            VehicleType.SHIP to "🚢 Nave",
            VehicleType.AIRPLANE to "✈️ Aereo"
        )
        vehicles.forEach { (type, label) ->
            val chip = Chip(this).apply {
                text = label
                isCheckable = true
                isChecked = type == selectedVehicle
                setTextColor(android.graphics.Color.WHITE)
                chipBackgroundColor = android.content.res.ColorStateList.valueOf(
                    if (type == selectedVehicle) 0x40FFFFFF.toInt() else 0x15FFFFFF.toInt()
                )
                chipStrokeColor = android.content.res.ColorStateList.valueOf(0x30FFFFFF.toInt())
                chipStrokeWidth = 1f
                setOnCheckedChangeListener { _, checked ->
                    if (checked) {
                        selectedVehicle = type
                        sendVehicleUpdate(type)
                    }
                }
            }
            binding.vehicleSelector.addView(chip)
        }
    }

    private fun setupSliders() {
        binding.seekIntensity.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                binding.tvIntensity.text = "%"
                if (fromUser) sendIntensityUpdate(progress / 100f)
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })

        binding.seekInertia.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, progress: Int, fromUser: Boolean) {
                binding.tvInertia.text = if (progress < 33) "Immediato" else if (progress < 66) "Bilanciato" else "Fluido"
                if (fromUser) sendInertiaUpdate(progress / 100f)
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
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:")))
                    binding.switchOverlay.isChecked = false
                } else {
                    startService(Intent(this, OverlayService::class.java))
                }
            } else {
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
