package com.motionease.ui

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.motionease.R
import com.motionease.util.LocaleHelper

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var prefs: SharedPreferences
    private lateinit var btnNext: com.google.android.material.button.MaterialButton
    private lateinit var btnSkip: TextView
    private lateinit var dotsContainer: LinearLayout

    data class OnboardingPage(
        val emoji: String,
        val title: String,
        val subtitle: String,
        val body: String,
        val isPermission: Boolean = false,
        val isDemo: Boolean = false
    )

    private val pages by lazy {
        listOf(
            OnboardingPage(
                emoji = "🧠",
                title = getString(R.string.onb_title_1),
                subtitle = getString(R.string.onb_sub_1),
                body = getString(R.string.onb_body_1)
            ),
            OnboardingPage(
                emoji = "✨",
                title = getString(R.string.onb_title_2),
                subtitle = getString(R.string.onb_sub_2),
                body = getString(R.string.onb_body_2),
                isDemo = true
            ),
            OnboardingPage(
                emoji = "🚗",
                title = getString(R.string.onb_title_3),
                subtitle = getString(R.string.onb_sub_3),
                body = getString(R.string.onb_body_3)
            ),
            OnboardingPage(
                emoji = "🔓",
                title = getString(R.string.onb_title_4),
                subtitle = getString(R.string.onb_sub_4),
                body = getString(R.string.onb_body_4),
                isPermission = true
            )
        )
    }

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.applyLocale(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("motionease_settings", MODE_PRIVATE)

        // Se onboarding già completato vai alla main
        if (prefs.getBoolean("onboarding_done", false)) {
            startMain()
            return
        }

        setupUI()
    }

    private fun setupUI() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#050508"))
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        viewPager = ViewPager2(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
            )
            orientation = ViewPager2.ORIENTATION_VERTICAL
            adapter = OnboardingAdapter()
        }

        // Dots indicator
        dotsContainer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(40)
            )
        }

        // Bottom buttons
        val bottomBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER_VERTICAL
            setPadding(dp(28), dp(8), dp(28), dp(32))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        btnSkip = TextView(this).apply {
            text = getString(R.string.onb_skip)
            textSize = 14f
            setTextColor(Color.parseColor("#60FFFFFF"))
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            setOnClickListener { finishOnboarding() }
        }

        btnNext = com.google.android.material.button.MaterialButton(this).apply {
            text = getString(R.string.onb_next)
            textSize = 14f
            setTextColor(Color.parseColor("#050508"))
            layoutParams = LinearLayout.LayoutParams(dp(140), dp(52))
        }

        bottomBar.addView(btnSkip)
        bottomBar.addView(btnNext)

        root.addView(viewPager)
        root.addView(dotsContainer)
        root.addView(bottomBar)
        setContentView(root)

        setupDots()
        setupViewPager()
        setupButton()
    }

    private fun setupDots() {
        dotsContainer.removeAllViews()
        for (i in pages.indices) {
            val dot = View(this).apply {
                val size = if (i == viewPager.currentItem) dp(10) else dp(6)
                layoutParams = LinearLayout.LayoutParams(size, size).also {
                    it.marginEnd = dp(6)
                    it.gravity = android.view.Gravity.CENTER_VERTICAL
                }
                background = android.graphics.drawable.GradientDrawable().apply {
                    shape = android.graphics.drawable.GradientDrawable.OVAL
                    setColor(if (i == viewPager.currentItem)
                        Color.parseColor("#2AD4E8")
                    else
                        Color.parseColor("#30FFFFFF"))
                }
            }
            dotsContainer.addView(dot)
        }
    }

    private fun setupViewPager() {
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                setupDots()
                val isLast = position == pages.size - 1
                btnNext.text = if (isLast) getString(R.string.onb_start) else getString(R.string.onb_next)
                btnSkip.visibility = if (isLast) View.INVISIBLE else View.VISIBLE

                // Pagina permessi — controlla se già concessi
                if (isLast && Settings.canDrawOverlays(this@OnboardingActivity)) {
                    btnNext.text = getString(R.string.onb_start)
                }
            }
        })
    }

    private fun setupButton() {
        btnNext.setBackgroundColor(Color.parseColor("#2AD4E8"))
        btnNext.setOnClickListener {
            val current = viewPager.currentItem
            if (current == pages.size - 1) {
                // Ultima pagina
                if (!Settings.canDrawOverlays(this)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")))
                } else {
                    finishOnboarding()
                }
            } else {
                viewPager.currentItem = current + 1
            }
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

        inner class PageHolder(val root: View) : RecyclerView.ViewHolder(root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageHolder {
            val page = buildPage(pages[0]) // placeholder
            return PageHolder(page)
        }

        override fun onBindViewHolder(holder: PageHolder, position: Int) {
            val container = holder.root as ViewGroup
            container.removeAllViews()
            buildPageContent(container, pages[position])
        }

        override fun getItemCount() = pages.size

        private fun buildPage(page: OnboardingPage): ViewGroup {
            return FrameLayout(this@OnboardingActivity).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
        }

        private fun buildPageContent(container: ViewGroup, page: OnboardingPage) {
            val scroll = ScrollView(this@OnboardingActivity).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
            val inner = LinearLayout(this@OnboardingActivity).apply {
                orientation = LinearLayout.VERTICAL
                gravity = android.view.Gravity.CENTER_HORIZONTAL
                setPadding(dp(36), dp(80), dp(36), dp(40))
            }

            // Emoji grande
            inner.addView(TextView(this@OnboardingActivity).apply {
                text = page.emoji
                textSize = 64f
                gravity = android.view.Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.bottomMargin = dp(32) }
            })

            // Titolo
            inner.addView(TextView(this@OnboardingActivity).apply {
                text = page.title
                textSize = 28f
                setTextColor(Color.WHITE)
                gravity = android.view.Gravity.CENTER
                typeface = android.graphics.Typeface.create("sans-serif-light", android.graphics.Typeface.NORMAL)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.bottomMargin = dp(12) }
            })

            // Sottotitolo
            inner.addView(TextView(this@OnboardingActivity).apply {
                text = page.subtitle
                textSize = 16f
                setTextColor(Color.parseColor("#2AD4E8"))
                gravity = android.view.Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.bottomMargin = dp(28) }
            })

            // Body text in card
            val card = LinearLayout(this@OnboardingActivity).apply {
                orientation = LinearLayout.VERTICAL
                background = resources.getDrawable(R.drawable.bg_glass_card, theme)
                setPadding(dp(20), dp(20), dp(20), dp(20))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.bottomMargin = dp(24) }
            }
            card.addView(TextView(this@OnboardingActivity).apply {
                text = page.body
                textSize = 15f
                setTextColor(Color.parseColor("#CCffffff"))
                lineSpacingMultiplier = 1.5f
                gravity = android.view.Gravity.START
            })
            inner.addView(card)

            // Demo particelle
            if (page.isDemo) {
                val demoView = com.motionease.overlay.MotionOverlayView(this@OnboardingActivity).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, dp(160)
                    ).also { it.bottomMargin = dp(16) }
                    background = resources.getDrawable(R.drawable.bg_glass_card, theme)
                }
                inner.addView(demoView)
            }

            // Permesso button extra
            if (page.isPermission && !Settings.canDrawOverlays(this@OnboardingActivity)) {
                inner.addView(com.google.android.material.button.MaterialButton(this@OnboardingActivity).apply {
                    text = getString(R.string.onb_grant_permission)
                    setTextColor(Color.parseColor("#050508"))
                    setBackgroundColor(Color.parseColor("#2AD4E8"))
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, dp(52)
                    )
                    setOnClickListener {
                        startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                            Uri.parse("package:${packageName}")))
                    }
                })
            }

            scroll.addView(inner)
            container.addView(scroll)
        }
    }
}