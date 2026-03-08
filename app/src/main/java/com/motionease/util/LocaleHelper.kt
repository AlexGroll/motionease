package com.motionease.util

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object LocaleHelper {
    fun applyLocale(context: Context): Context {
        val prefs = context.getSharedPreferences("motionease_settings", Context.MODE_PRIVATE)
        val langCode = prefs.getString("language", "auto") ?: "auto"
        if (langCode == "auto") return context
        val locale = Locale(langCode)
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }
}