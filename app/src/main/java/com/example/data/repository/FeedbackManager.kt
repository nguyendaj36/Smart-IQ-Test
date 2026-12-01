package com.example.data.repository

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

class FeedbackManager(private val context: Context) {

    fun playSelectionFeedback(soundEnabled: Boolean, vibrationEnabled: Boolean) {
        if (vibrationEnabled) vibrate(18L)
        if (soundEnabled) playTone(ToneGenerator.TONE_PROP_BEEP, 35)
    }

    fun playResultFeedback(isCorrect: Boolean, soundEnabled: Boolean, vibrationEnabled: Boolean) {
        if (vibrationEnabled) vibrate(if (isCorrect) 28L else 55L)
        if (soundEnabled) {
            val tone = if (isCorrect) ToneGenerator.TONE_PROP_ACK else ToneGenerator.TONE_PROP_NACK
            playTone(tone, 80)
        }
    }

    fun playCompleteFeedback(soundEnabled: Boolean, vibrationEnabled: Boolean) {
        if (vibrationEnabled) vibrate(65L)
        if (soundEnabled) playTone(ToneGenerator.TONE_PROP_BEEP2, 140)
    }

    private fun playTone(toneType: Int, durationMs: Int) {
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 45)
            toneGen.startTone(toneType, durationMs)
            // Release asynchronously or shortly after via small safe handle
            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(
                { runCatching { toneGen.release() } },
                (durationMs + 120).toLong()
            )
        } catch (_: Exception) {
            // Safely ignore on devices without audio stream support
        }
    }

    @Suppress("DEPRECATION")
    private fun vibrate(durationMs: Long) {
        try {
            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val manager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                manager?.defaultVibrator
            } else {
                context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
            if (vibrator?.hasVibrator() == true) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator.vibrate(
                        VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE)
                    )
                } else {
                    vibrator.vibrate(durationMs)
                }
            }
        } catch (_: Exception) {
            // Gracefully ignore if hardware vibration unavailable
        }
    }
}
