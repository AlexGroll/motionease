package com.motionease

import android.content.Intent
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.motionease.overlay.OverlayService

class MotionEaseTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    override fun onClick() {
        super.onClick()
        val prefs = getSharedPreferences("motionease_settings", MODE_PRIVATE)
        val isActive = prefs.getBoolean("overlay_active", false)
        if (isActive) {
            stopOverlay()
        } else {
            startOverlay()
        }
        updateTile()
    }

    private fun startOverlay() {
        val intent = Intent(this, OverlayService::class.java)
        startForegroundService(intent)
        getSharedPreferences("motionease_settings", MODE_PRIVATE)
            .edit().putBoolean("overlay_active", true).apply()
    }

    private fun stopOverlay() {
        sendBroadcast(Intent(OverlayService.ACTION_STOP))
        getSharedPreferences("motionease_settings", MODE_PRIVATE)
            .edit().putBoolean("overlay_active", false).apply()
    }

    private fun updateTile() {
        val prefs = getSharedPreferences("motionease_settings", MODE_PRIVATE)
        val isActive = prefs.getBoolean("overlay_active", false)
        qsTile?.apply {
            state = if (isActive) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            label = "MotionEase"
            contentDescription = if (isActive) "Overlay attivo" else "Overlay inattivo"
            icon = android.graphics.drawable.Icon.createWithResource(
                this@MotionEaseTileService, R.drawable.ic_notification
            )
            updateTile()
        }
    }
}