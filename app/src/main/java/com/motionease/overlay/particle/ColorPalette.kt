package com.motionease.overlay.particle
import androidx.annotation.ColorInt
enum class ColorPalette(val colors: List<Int>) {
    PASTEL(listOf(0xFFB5EAD7.toInt(), 0xFFC7CEEA.toInt(), 0xFFFFDAC1.toInt(), 0xFFFF9AA2.toInt(), 0xFFFFFFB7.toInt())),
    NEON(listOf(0xFF00FFFF.toInt(), 0xFFFF00FF.toInt(), 0xFF00FF00.toInt(), 0xFFFF0066.toInt(), 0xFF00CCFF.toInt())),
    OCEAN(listOf(0xFF0077B6.toInt(), 0xFF00B4D8.toInt(), 0xFF90E0EF.toInt(), 0xFFCAF0F8.toInt(), 0xFF48CAE4.toInt())),
    SUNSET(listOf(0xFFFF6B6B.toInt(), 0xFFFF8E53.toInt(), 0xFFFFCC02.toInt(), 0xFFFF6B9D.toInt(), 0xFFC44569.toInt())),
    GALAXY(listOf(0xFF6C63FF.toInt(), 0xFFA855F7.toInt(), 0xFF3B82F6.toInt(), 0xFF8B5CF6.toInt(), 0xFF06B6D4.toInt())),
    WINTER(listOf(0xFFE0F2FE.toInt(), 0xFFBAE6FD.toInt(), 0xFF7DD3FC.toInt(), 0xFF38BDF8.toInt(), 0xFFFFFFFF.toInt())),
    // Sempre visibile su sfondi chiari (particelle scure)
    DARK(listOf(0xFF000000.toInt(), 0xFF1A1A1A.toInt(), 0xFF333333.toInt(), 0xFF4D4D4D.toInt(), 0xFF222222.toInt())),
    // Sempre visibile su sfondi scuri (particelle chiare)
    LIGHT(listOf(0xFFFFFFFF.toInt(), 0xFFE0E0E0.toInt(), 0xFFF5F5F5.toInt(), 0xFFCCCCCC.toInt(), 0xFFEEEEEE.toInt())),
    // Alterna bianco e nero - visibile su qualsiasi sfondo
    CONTRAST(listOf(0xFFFFFFFF.toInt(), 0xFF000000.toInt(), 0xFFFFFFFF.toInt(), 0xFF000000.toInt(), 0xFFFFFFFF.toInt()))
}