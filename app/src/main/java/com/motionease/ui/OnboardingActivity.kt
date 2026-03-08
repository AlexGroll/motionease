package com.motionease.ui

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.button.MaterialButton
import com.motionease.R
import com.motionease.util.LocaleHelper

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var prefs: SharedPreferences
    private lateinit var btnNext: MaterialButton
    private lateinit var btnBack: MaterialButton
    private lateinit var dotsContainer: LinearLayout

    data class OnboardingPage(
        val iconRes: Int,
        val title: String,
        val subtitle: String,
        val body: String,
        val isPermission: Boolean = false
    )

    private val pages by lazy { listOf(
        OnboardingPage(R.drawable.ic_onb_brain, getString(R.string.onb_title_1), getString(R.string.onb_sub_1), getString(R.string.onb_body_1)),
        OnboardingPage(R.drawable.ic_onb_sparkle, getString(R.string.onb_title_2), getString(R.string.onb_sub_2), getString(R.string.onb_body_2)),
        OnboardingPage(R.drawable.ic_onb_car, getString(R.string.onb_title_3), getString(R.string.onb_sub_3), getString(R.string.onb_body_3)),
        OnboardingPage(R.drawable.ic_onb_unlock, getString(R.string.onb_title_4), getString(R.string.onb_sub_4), getString(R.string.onb_body_4), true)
    )}

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.applyLocale(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("motionease_settings", MODE_PRIVATE)
        if (prefs.getBoolean("onboarding_done", false)) { startMain(); return }
        setupUI()
    }

    private fun setupUI() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#050508"))
            layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
        }

        viewPager = ViewPager2(this).apply {
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f)
            orientation = ViewPager2.ORIENTATION_HORIZONTAL
            adapter = OnboardingAdapter()
            isUserInputEnabled = true
        }

        // Dots
        dotsContainer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(32))
        }

        // Buttons row
        val btnRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(24), dp(8), dp(24), dp(40))
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        }

        btnBack = MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
            text = getString(R.string.onb_back)
            textSize = 14f
            setTextColor(Color.parseColor("#60FFFFFF"))
            layoutParams = LinearLayout.LayoutParams(0, dp(52), 1f).also { it.marginEnd = dp(12) }
            setBackgroundColor(Color.TRANSPARENT)
            strokeColor = android.content.res.ColorStateList.valueOf(Color.parseColor("#20FFFFFF"))
            strokeWidth = 1
            visibility = View.INVISIBLE
            setOnClickListener {
                if (viewPager.currentItem > 0) viewPager.currentItem -= 1
            }
        }

        btnNext = MaterialButton(this).apply {
            text = getString(R.string.onb_next)
            textSize = 14f
            setTextColor(Color.parseColor("#050508"))
            layoutParams = LinearLayout.LayoutParams(0, dp(52), 1f)
            setBackgroundColor(Color.parseColor("#2AD4E8"))
            cornerRadius = dp(26)
            setOnClickListener {
                val current = viewPager.currentItem
                if (current == pages.size - 1) {
                    if (!Settings.canDrawOverlays(this@OnboardingActivity)) {
                        startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
                    } else {
                        finishOnboarding()
                    }
                } else {
                    viewPager.currentItem = current + 1
                }
            }
        }

        btnRow.addView(btnBack)
        btnRow.addView(btnNext)
        root.addView(viewPager)
        root.addView(dotsContainer)
        root.addView(btnRow)
        setContentView(root)

        setupDots()
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                setupDots()
                val isLast = position == pages.size - 1
                btnNext.text = if (isLast) getString(R.string.onb_start) else getString(R.string.onb_next)
                btnBack.visibility = if (position == 0) View.INVISIBLE else View.VISIBLE
            }
        })
    }

    private fun setupDots() {
        dotsContainer.removeAllViews()
        for (i in pages.indices) {
            val isSelected = i == viewPager.currentItem
            val dot = View(this).apply {
                val w = if (isSelected) dp(24) else dp(8)
                val h = dp(8)
                layoutParams = LinearLayout.LayoutParams(w, h).also {
                    it.marginEnd = dp(6)
                    it.gravity = Gravity.CENTER_VERTICAL
                }
                background = android.graphics.drawable.GradientDrawable().apply {
                    cornerRadius = dp(4).toFloat()
                    setColor(if (isSelected) Color.parseColor("#2AD4E8") else Color.parseColor("#25FFFFFF"))
                }
            }
            dotsContainer.addView(dot)
        }
    }

    private fun finishOnboarding() {
        prefs.edit().putBoolean("onboarding_done", true).apply()
        startMain()
    }

    private fun startMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    inner class OnboardingAdapter : RecyclerView.Adapter<OnboardingAdapter.PageHolder>() {
        inner class PageHolder(val container: FrameLayout) : RecyclerView.ViewHolder(container)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
            PageHolder(FrameLayout(this@OnboardingActivity).apply {
                layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
            })

        override fun onBindViewHolder(holder: PageHolder, position: Int) {
            holder.container.removeAllViews()
            val scroll = ScrollView(this@OnboardingActivity).apply {
                layoutParams = FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT)
            }
            val inner = LinearLayout(this@OnboardingActivity).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER_HORIZONTAL
                setPadding(dp(32), dp(72), dp(32), dp(32))
            }
            val page = pages[position]

            // Icon
            inner.addView(ImageView(this@OnboardingActivity).apply {
                setImageResource(page.iconRes)
                layoutParams = LinearLayout.LayoutParams(dp(100), dp(100)).also {
                    it.gravity = Gravity.CENTER_HORIZONTAL
                    it.bottomMargin = dp(36)
                }
            })

            // Titolo
            inner.addView(TextView(this@OnboardingActivity).apply {
                text = page.title
                textSize = 30f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                typeface = Typeface.create("sans-serif-light", Typeface.NORMAL)
                layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT).also { it.bottomMargin = dp(10) }
            })

            // Sottotitolo cyan
            inner.addView(TextView(this@OnboardingActivity).apply {
                text = page.subtitle
                textSize = 15f
                setTextColor(Color.parseColor("#2AD4E8"))
                gravity = Gravity.CENTER
                letterSpacing = 0.02f
                layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT).also { it.bottomMargin = dp(32) }
            })

            // Card glassmorphism con body
            inner.addView(LinearLayout(this@OnboardingActivity).apply {
                orientation = LinearLayout.VERTICAL
                background = resources.getDrawable(R.drawable.bg_glass_card, theme)
                setPadding(dp(22), dp(22), dp(22), dp(22))
                layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT).also { it.bottomMargin = dp(24) }
                addView(TextView(this@OnboardingActivity).apply {
                    text = page.body
                    textSize = 15f
                    setTextColor(Color.parseColor("#CCffffff"))
                    setLineSpacing(0f, 1.6f)
                })
            })

            // Permesso extra button
            if (page.isPermission && !Settings.canDrawOverlays(this@OnboardingActivity)) {
                inner.addView(MaterialButton(this@OnboardingActivity).apply {
                    text = getString(R.string.onb_grant_permission)
                    setTextColor(Color.parseColor("#050508"))
                    setBackgroundColor(Color.parseColor("#2AD4E8"))
                    cornerRadius = dp(26)
                    layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(52))
                    setOnClickListener {
                        startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
                    }
                })
            }

            scroll.addView(inner)
            holder.container.addView(scroll)
        }

        override fun getItemCount() = pages.size
    }
}