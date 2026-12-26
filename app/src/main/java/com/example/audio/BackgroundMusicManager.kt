package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import com.example.R

/**
 * Manages Panjomestan's seamless looping background music (`res/raw/panjomestan_bgm.ogg`).
 * Respects user sound settings and Android lifecycle (auto-pauses in background).
 */
class BackgroundMusicManager(context: Context) {

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private var mediaPlayer: MediaPlayer? = null

    private var isEnabled: Boolean = true
    private var isInForeground: Boolean = false
    private var isDucked: Boolean = false
    private var currentVolume: Float = 0f

    private val normalVolume: Float = 0.42f
    private val duckedVolume: Float = 0.10f
    private val targetVolume: Float get() = if (isDucked) duckedVolume else normalVolume
    private var fadeRunnable: Runnable? = null

    private fun ensurePlayer(): MediaPlayer? {
        mediaPlayer?.let { return it }
        return try {
            val afd = appContext.resources.openRawResourceFd(R.raw.panjomestan_bgm) ?: return null
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                isLooping = true
                setVolume(0f, 0f)
                prepare()
            }
            mediaPlayer = player
            player
        } catch (_: Exception) {
            null
        }
    }

    fun setEnabled(enabled: Boolean) {
        if (isEnabled == enabled) {
            syncPlayback()
            return
        }
        isEnabled = enabled
        syncPlayback()
    }

    fun setDucked(ducked: Boolean) {
        if (isDucked == ducked) return
        isDucked = ducked
        if (isEnabled && isInForeground) {
            fadeTo(targetVolume, pauseOnEnd = false)
        }
    }

    fun onForeground() {
        isInForeground = true
        syncPlayback()
    }

    fun onBackground() {
        isInForeground = false
        cancelFade()
        try {
            mediaPlayer?.let { player ->
                if (player.isPlaying) {
                    player.pause()
                }
            }
        } catch (_: Exception) {
            // Safe guard for devices without active audio sink
        }
    }

    private fun syncPlayback() {
        if (isEnabled && isInForeground) {
            startWithFadeIn()
        } else {
            pauseWithFadeOut()
        }
    }

    private fun startWithFadeIn() {
        val player = ensurePlayer() ?: return
        try {
            if (!player.isPlaying) {
                player.setVolume(currentVolume, currentVolume)
                player.start()
            }
            fadeTo(targetVolume, pauseOnEnd = false)
        } catch (_: Exception) {
            // Safe guard
        }
    }

    private fun pauseWithFadeOut() {
        val player = mediaPlayer ?: return
        try {
            if (player.isPlaying) {
                fadeTo(0f, pauseOnEnd = true)
            }
        } catch (_: Exception) {
            // Safe guard
        }
    }

    private fun fadeTo(target: Float, pauseOnEnd: Boolean) {
        cancelFade()
        val steps = 10
        val stepDelayMs = 45L
        val startVol = currentVolume
        var step = 0

        val runnable = object : Runnable {
            override fun run() {
                step++
                val fraction = (step.toFloat() / steps).coerceIn(0f, 1f)
                currentVolume = startVol + (target - startVol) * fraction
                val player = mediaPlayer ?: return
                try {
                    player.setVolume(currentVolume, currentVolume)
                    if (step < steps) {
                        mainHandler.postDelayed(this, stepDelayMs)
                    } else if (pauseOnEnd && player.isPlaying) {
                        player.pause()
                    }
                } catch (_: Exception) {
                    // Safe guard
                }
            }
        }
        fadeRunnable = runnable
        mainHandler.post(runnable)
    }

    private fun cancelFade() {
        fadeRunnable?.let { mainHandler.removeCallbacks(it) }
        fadeRunnable = null
    }

    fun release() {
        cancelFade()
        try {
            mediaPlayer?.let { player ->
                if (player.isPlaying) player.stop()
                player.release()
            }
        } catch (_: Exception) {
            // Safe guard
        } finally {
            mediaPlayer = null
        }
    }
}
