package com.motionease.ui

import android.content.Intent
import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.chip.Chip
import com.motionease.databinding.ActivitySettingsBinding
import com.motionease.overlay.OverlayService
import com.motionease.overlay.particle.ColorPalette
import com.motionease.overlay.particle.ParticleShape
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private var selectedShape = ParticleShape.CIRCLE
    private var selectedPalette = ColorPalette.PASTEL

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Impostazioni particelle"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupShapeSelector()
        setupPaletteSelector()
        setupSliders()

        binding.btnSave.setOnClickListener {
            saveSettings()
            Toast.makeText(this, "Impostazioni salvate!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun setupShapeSelector() {
        val shapes = listOf(
            ParticleShape.CIRCLE    to "⬤ Pallini",
            ParticleShape.STAR      to "★ Stelle",
            ParticleShape.HEART     to "♥ Cuori",
            ParticleShape.WAVE      to "〜 Onde",
            ParticleShape.SNOWFLAKE to "❄ Fiocchi",
            ParticleShape.TRIANGLE  to "▲ Triangoli"
        )
        shapes.forEach { (shape, label) ->
            val chip = Chip(this).apply {
                text = label
                isCheckable = true
                isChecked = shape == selectedShape
                setOnCheckedChangeListener { _, checked ->
                    if (checked) selectedShape = shape
                }
            }
            binding.shapeSelector.addView(chip)
        }
    }

    private fun setupPaletteSelector() {
        val palettes = listOf(
            ColorPalette.PASTEL  to "🌸 Pastello",
            ColorPalette.NEON    to "⚡ Neon",
            ColorPalette.OCEAN   to "🌊 Oceano",
            ColorPalette.SUNSET  to "🌅 Tramonto",
            ColorPalette.GALAXY  to "🌌 Galassia",
            ColorPalette.WINTER  to "❄️ Inverno"
        )
        palettes.forEach { (palette, label) ->
            val chip = Chip(this).apply {
                text = label
                isCheckable = true
                isChecked = palette == selectedPalette
                setOnCheckedChangeListener { _, checked ->
                    if (checked) selectedPalette = palette
                }
            }
            binding.paletteSelector.addView(chip)
        }
    }

    private fun setupSliders() {
        binding.seekParticleCount.max = 18
        binding.seekOpacity.max = 95
        binding.seekSize.max = 20
        binding.seekParticleCount.progress = 6
        binding.seekOpacity.progress = 75
        binding.seekSize.progress = 6
    }

    private fun saveSettings() {
        val count = binding.seekParticleCount.progress + 6
        val opacity = (binding.seekOpacity.progress + 5) / 100f
        val size = (binding.seekSize.progress + 4).toFloat()

        startService(Intent(this, OverlayService::class.java).apply {
            action = OverlayService.ACTION_UPDATE_PARTICLES
            putExtra(OverlayService.EXTRA_SHAPE, selectedShape)
            putExtra(OverlayService.EXTRA_PALETTE, selectedPalette)
            putExtra(OverlayService.EXTRA_OPACITY, opacity)
            putExtra(OverlayService.EXTRA_SIZE, size)
            putExtra(OverlayService.EXTRA_COUNT, count)
        })
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
