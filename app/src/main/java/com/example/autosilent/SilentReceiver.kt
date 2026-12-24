package com.example.autosilent

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.AudioManager

class SilentReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (!notificationManager.isNotificationPolicyAccessGranted) return

        val targetMode = intent.getIntExtra(
            EXTRA_RINGER_MODE,
            AudioManager.RINGER_MODE_SILENT
        )

        val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        audioManager.ringerMode = targetMode
    }

    companion object {
        const val EXTRA_RINGER_MODE = "extra_ringer_mode"
    }
}
