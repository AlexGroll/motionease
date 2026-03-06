package com.motionease.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.motionease.R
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
        setupShapeSelector()
        setupPaletteSelector()
        setupSliders()
        binding.btnSave.setOnClickListener {
            saveSettings()
            Toast.makeText(this, "Salvato", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun makeIconButton(iconRes: Int, label: String, isSelected: Boolean, onClick: () -> Unit): LinearLayout {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = android.view.Gravity.CENTER
            background = if (isSelected)
                resources.getDrawable(R.drawable.bg_chip_selected, theme)
            else
                resources.getDrawable(R.drawable.bg_chip_normal, theme)
            setPadding(28, 20, 28, 20)
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.marginEnd = 10
            layoutParams = lp
            setOnClickListener { onClick() }
        }
        val icon = ImageView(this).apply {
            setImageResource(iconRes)
            layoutParams = LinearLayout.LayoutParams(28, 28).also { it.bottomMargin = 6 }
            if (isSelected) setColorFilter(android.graphics.Color.parseColor("#2AD4E8"))
            else setColorFilter(android.graphics.Color.parseColor("#80FFFFFF"))
        }
        val text = TextView(this).apply {
            text = label
            textSize = 10f
            setTextColor(if (isSelected) android.graphics.Color.parseColor("#2AD4E8")
                         else android.graphics.Color.parseColor("#80FFFFFF"))
            letterSpacing = 0.05f
        }
        container.addView(icon)
        container.addView(text)
        return container
    }

    private fun setupShapeSelector() {
        val shapes = listOf(
            Triple(ParticleShape.CIRCLE,    R.drawable.ic_circle,   "Pallini"),
            Triple(ParticleShape.STAR,      R.drawable.ic_star,     "Stelle"),
            Triple(ParticleShape.HEART,     R.drawable.ic_heart,    "Cuori"),
            Triple(ParticleShape.WAVE,      R.drawable.ic_wave,     "Onde"),
            Triple(ParticleShape.SNOWFLAKE, R.drawable.ic_snowflake,"Fiocchi"),
            Triple(ParticleShape.TRIANGLE,  R.drawable.ic_triangle, "Triangoli")
        )
        fun refresh() {
            binding.shapeSelector.removeAllViews()
            shapes.forEach { (shape, icon, label) ->
                binding.shapeSelector.addView(
                    makeIconButton(icon, label, shape == selectedShape) {
                        selectedShape = shape
                        refresh()
                    }
                )
            }
        }
        refresh()
    }

    private fun setupPaletteSelector() {
        val palettes = listOf(
            Triple(ColorPalette.PASTEL,  R.drawable.ic_circle, "Pastello"),
            Triple(ColorPalette.NEON,    R.drawable.ic_circle, "Neon"),
            Triple(ColorPalette.OCEAN,   R.drawable.ic_circle, "Oceano"),
            Triple(ColorPalette.SUNSET,  R.drawable.ic_circle, "Tramonto"),
            Triple(ColorPalette.GALAXY,  R.drawable.ic_circle, "Galassia"),
            Triple(ColorPalette.WINTER,  R.drawable.ic_circle, "Inverno")
        )
        fun refresh() {
            binding.paletteSelector.removeAllViews()
            palettes.forEach { (palette, icon, label) ->
                binding.paletteSelector.addView(
                    makeIconButton(icon, label, palette == selectedPalette) {
                        selectedPalette = palette
                        refresh()
                    }
                )
            }
        }
        refresh()
    }

    private fun setupSliders() {
        binding.seekParticleCount.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) {
                binding.tvParticleCount.text = ""
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
        binding.seekOpacity.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) {
                binding.tvOpacity.text = "%"
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
        binding.seekSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) {
                binding.tvSize.text = "dp"
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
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

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
