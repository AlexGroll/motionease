package com.motionease.ui

import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.LocaleList
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.motionease.R
import com.motionease.databinding.ActivitySettingsBinding
import com.motionease.overlay.OverlayService
import com.motionease.overlay.particle.ColorPalette
import com.motionease.overlay.particle.ParticleShape
import android.content.Context
import com.motionease.util.LocaleHelper
import dagger.hilt.android.AndroidEntryPoint
import java.util.Locale

@AndroidEntryPoint
class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var prefs: SharedPreferences
    private var selectedShape = ParticleShape.CIRCLE
    private var selectedPalette = ColorPalette.PASTEL

    data class LangOption(val code: String, val label: String, val flag: String)

    private val languages = listOf(
        LangOption("auto", "Automatica", "🌐"),
        LangOption("it",   "Italiano",   "🇮🇹"),
        LangOption("en",   "English",    "🇬🇧"),
        LangOption("es",   "Español",    "🇪🇸"),
        LangOption("fr",   "Français",   "🇫🇷"),
        LangOption("de",   "Deutsch",    "🇩🇪"),
        LangOption("pt",   "Português",  "🇧🇷"),
        LangOption("ja",   "日本語",      "🇯🇵"),
        LangOption("zh",   "中文",        "🇨🇳")
    )

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.applyLocale(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefs = getSharedPreferences("motionease_settings", MODE_PRIVATE)
        loadPreferences()
        setupShapeSelector()
        setupPaletteSelector()
        setupLanguageSelector()
        setupSliders()
        binding.btnSave.setOnClickListener {
            savePreferences()
            Toast.makeText(this, getString(R.string.saved), Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun loadPreferences() {
        val shapeName = prefs.getString("shape", ParticleShape.CIRCLE.name)
        val paletteName = prefs.getString("palette", ColorPalette.PASTEL.name)
        selectedShape = try { ParticleShape.valueOf(shapeName!!) } catch (e: Exception) { ParticleShape.CIRCLE }
        selectedPalette = try { ColorPalette.valueOf(paletteName!!) } catch (e: Exception) { ColorPalette.PASTEL }
        binding.seekParticleCount.progress = prefs.getInt("count", 6)
        binding.seekOpacity.progress = prefs.getInt("opacity", 75)
        binding.seekSize.progress = prefs.getInt("size", 6)
        binding.tvParticleCount.text = "${binding.seekParticleCount.progress + 6}"
        binding.tvOpacity.text = "${binding.seekOpacity.progress + 5}%"
        binding.tvSize.text = "${binding.seekSize.progress + 4}dp"
    }

    private fun savePreferences() {
        prefs.edit()
            .putString("shape", selectedShape.name)
            .putString("palette", selectedPalette.name)
            .putInt("count", binding.seekParticleCount.progress)
            .putInt("opacity", binding.seekOpacity.progress)
            .putInt("size", binding.seekSize.progress)
            .apply()
    }

    private fun sendLiveUpdate() {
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

    private fun applyLanguage(code: String) {
        val locale = if (code == "auto") {
            prefs.edit().remove("language").apply()
            LocaleList.getDefault()[0]
        } else {
            prefs.edit().putString("language", code).apply()
            Locale(code)
        }
        val config = resources.configuration
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
        // Riavvia activity per applicare
        recreate()
    }

    private fun setupLanguageSelector() {
        val savedLang = prefs.getString("language", "auto") ?: "auto"
        fun refresh() {
            binding.languageSelector.removeAllViews()
            languages.forEach { lang ->
                val isSelected = lang.code == savedLang
                val btn = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    background = if (isSelected)
                        resources.getDrawable(R.drawable.bg_chip_selected, theme)
                    else
                        resources.getDrawable(R.drawable.bg_chip_normal, theme)
                    setPadding(dp(12), dp(12), dp(12), dp(12))
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).also { it.bottomMargin = dp(6) }
                    setOnClickListener {
                        if (lang.code != savedLang) applyLanguage(lang.code)
                    }
                    addView(TextView(context).apply {
                        text = lang.flag
                        textSize = 20f
                        layoutParams = LinearLayout.LayoutParams(dp(36), LinearLayout.LayoutParams.WRAP_CONTENT)
                    })
                    addView(TextView(context).apply {
                        text = lang.label
                        textSize = 14f
                        setTextColor(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#CCFFFFFF"))
                        layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                    })
                    if (isSelected) {
                        addView(TextView(context).apply {
                            text = "✓"
                            textSize = 16f
                            setTextColor(Color.parseColor("#2AD4E8"))
                        })
                    }
                }
                binding.languageSelector.addView(btn)
            }
        }
        refresh()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun makeShapeButton(iconRes: Int, label: String, isSelected: Boolean, onClick: () -> Unit): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = if (isSelected)
                resources.getDrawable(R.drawable.bg_chip_selected, theme)
            else
                resources.getDrawable(R.drawable.bg_chip_normal, theme)
            setPadding(dp(4), dp(16), dp(4), dp(12))
            setOnClickListener { onClick() }
            addView(ImageView(context).apply {
                setImageResource(iconRes)
                layoutParams = LinearLayout.LayoutParams(dp(32), dp(32)).also {
                    it.bottomMargin = dp(8)
                    it.gravity = Gravity.CENTER_HORIZONTAL
                }
                setColorFilter(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#70FFFFFF"))
            })
            addView(TextView(context).apply {
                text = label
                textSize = 11f
                setTextColor(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#70FFFFFF"))
                gravity = Gravity.CENTER
            })
        }
    }

    private fun makePaletteButton(palette: ColorPalette, label: String, isSelected: Boolean, onClick: () -> Unit): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = if (isSelected)
                resources.getDrawable(R.drawable.bg_chip_selected, theme)
            else
                resources.getDrawable(R.drawable.bg_chip_normal, theme)
            setPadding(dp(4), dp(14), dp(4), dp(10))
            setOnClickListener { onClick() }
            addView(LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.bottomMargin = dp(8) }
                palette.colors.take(4).forEach { color ->
                    addView(android.view.View(context).apply {
                        background = GradientDrawable().apply {
                            shape = GradientDrawable.OVAL
                            setColor(color)
                        }
                        layoutParams = LinearLayout.LayoutParams(dp(10), dp(10)).also { it.marginEnd = dp(3) }
                    })
                }
            })
            addView(TextView(context).apply {
                text = label
                textSize = 11f
                setTextColor(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#70FFFFFF"))
                gravity = Gravity.CENTER
            })
        }
    }

    private fun buildGrid(container: LinearLayout, count: Int, builder: (Int) -> LinearLayout) {
        container.removeAllViews()
        val rows = Math.ceil(count / 3.0).toInt()
        for (row in 0 until rows) {
            val rowLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.bottomMargin = if (row < rows - 1) dp(8) else 0 }
                weightSum = 3f
            }
            for (col in 0..2) {
                val index = row * 3 + col
                if (index < count) {
                    rowLayout.addView(builder(index).apply {
                        layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).also {
                            if (col < 2) it.marginEnd = dp(6)
                        }
                    })
                } else {
                    rowLayout.addView(android.view.View(this).apply {
                        layoutParams = LinearLayout.LayoutParams(0, 1, 1f)
                    })
                }
            }
            container.addView(rowLayout)
        }
    }

    private fun setupShapeSelector() {
        val shapes = listOf(
            Triple(ParticleShape.CIRCLE,    R.drawable.ic_circle,    getString(R.string.shape_circle)),
            Triple(ParticleShape.STAR,      R.drawable.ic_star,      getString(R.string.shape_star)),
            Triple(ParticleShape.HEART,     R.drawable.ic_heart,     getString(R.string.shape_heart)),
            Triple(ParticleShape.WAVE,      R.drawable.ic_wave,      getString(R.string.shape_wave)),
            Triple(ParticleShape.SNOWFLAKE, R.drawable.ic_snowflake, getString(R.string.shape_snowflake)),
            Triple(ParticleShape.TRIANGLE,  R.drawable.ic_triangle,  getString(R.string.shape_triangle))
        )
        fun refresh() {
            buildGrid(binding.shapeSelector, shapes.size) { i ->
                val (shape, icon, label) = shapes[i]
                makeShapeButton(icon, label, shape == selectedShape) {
                    selectedShape = shape; refresh(); sendLiveUpdate()
                }
            }
        }
        refresh()
    }

    private fun setupPaletteSelector() {
        val palettes = listOf(
            ColorPalette.PASTEL   to getString(R.string.palette_pastel),
            ColorPalette.NEON     to getString(R.string.palette_neon),
            ColorPalette.OCEAN    to getString(R.string.palette_ocean),
            ColorPalette.SUNSET   to getString(R.string.palette_sunset),
            ColorPalette.GALAXY   to getString(R.string.palette_galaxy),
            ColorPalette.WINTER   to getString(R.string.palette_winter),
            ColorPalette.DARK     to getString(R.string.palette_dark),
            ColorPalette.LIGHT    to getString(R.string.palette_light),
            ColorPalette.CONTRAST to getString(R.string.palette_contrast)
        )
        fun refresh() {
            buildGrid(binding.paletteSelector, palettes.size) { i ->
                val (palette, label) = palettes[i]
                makePaletteButton(palette, label, palette == selectedPalette) {
                    selectedPalette = palette; refresh(); sendLiveUpdate()
                }
            }
        }
        refresh()
    }

    private fun setupSliders() {
        binding.seekParticleCount.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) {
                binding.tvParticleCount.text = "${p + 6}"
                if (fromUser) sendLiveUpdate()
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
        binding.seekOpacity.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) {
                binding.tvOpacity.text = "${p + 5}%"
                if (fromUser) sendLiveUpdate()
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
        binding.seekSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) {
                binding.tvSize.text = "${p + 4}dp"
                if (fromUser) sendLiveUpdate()
            }
            override fun onStartTrackingTouch(sb: SeekBar) {}
            override fun onStopTrackingTouch(sb: SeekBar) {}
        })
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}