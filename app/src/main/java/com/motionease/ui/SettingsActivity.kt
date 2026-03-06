package com.motionease.ui

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.*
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

    private fun makeShapeButton(iconRes: Int, label: String, isSelected: Boolean, onClick: () -> Unit): LinearLayout {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = android.view.Gravity.CENTER
            background = if (isSelected)
                resources.getDrawable(R.drawable.bg_chip_selected, theme)
            else
                resources.getDrawable(R.drawable.bg_chip_normal, theme)
            setPadding(8, 16, 8, 14)
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).also {
                it.marginEnd = 6
                it.marginStart = 6
            }
            setOnClickListener { onClick() }
        }
        val icon = ImageView(this).apply {
            setImageResource(iconRes)
            layoutParams = LinearLayout.LayoutParams(36, 36).also {
                it.bottomMargin = 8
                it.gravity = android.view.Gravity.CENTER_HORIZONTAL
            }
            setColorFilter(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#70FFFFFF"))
        }
        val text = TextView(this).apply {
            text = label
            textSize = 10f
            setTextColor(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#70FFFFFF"))
            gravity = android.view.Gravity.CENTER
        }
        container.addView(icon)
        container.addView(text)
        return container
    }

    private fun makePaletteButton(palette: ColorPalette, label: String, isSelected: Boolean, onClick: () -> Unit): LinearLayout {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = android.view.Gravity.CENTER
            background = if (isSelected)
                resources.getDrawable(R.drawable.bg_chip_selected, theme)
            else
                resources.getDrawable(R.drawable.bg_chip_normal, theme)
            setPadding(8, 14, 8, 12)
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).also {
                it.marginEnd = 6
                it.marginStart = 6
            }
            setOnClickListener { onClick() }
        }
        val dotsRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).also { it.bottomMargin = 8 }
        }
        palette.colors.take(4).forEach { color ->
            val dot = android.view.View(this).apply {
                background = GradientDrawable().apply {
                    shape = GradientDrawable.OVAL
                    setColor(color)
                }
                layoutParams = LinearLayout.LayoutParams(12, 12).also { it.marginEnd = 3 }
            }
            dotsRow.addView(dot)
        }
        val text = TextView(this).apply {
            text = label
            textSize = 10f
            setTextColor(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#70FFFFFF"))
            gravity = android.view.Gravity.CENTER
        }
        container.addView(dotsRow)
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
                binding.shapeSelector.addView(makeShapeButton(icon, label, shape == selectedShape) {
                    selectedShape = shape; refresh()
                })
            }
        }
        refresh()
    }

    private fun setupPaletteSelector() {
        val palettes = listOf(
            ColorPalette.PASTEL to "Pastello", ColorPalette.NEON to "Neon",
            ColorPalette.OCEAN to "Oceano", ColorPalette.SUNSET to "Tramonto",
            ColorPalette.GALAXY to "Galassia", ColorPalette.WINTER to "Inverno"
        )
        fun refresh() {
            binding.paletteSelector.removeAllViews()
            palettes.forEach { (palette, label) ->
                binding.paletteSelector.addView(makePaletteButton(palette, label, palette == selectedPalette) {
                    selectedPalette = palette; refresh()
                })
            }
        }
        refresh()
    }

    private fun setupSliders() {
        binding.seekParticleCount.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) { binding.tvParticleCount.text = "" }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
        binding.seekOpacity.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) { binding.tvOpacity.text = "%" }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
        binding.seekSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) { binding.tvSize.text = "dp" }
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
