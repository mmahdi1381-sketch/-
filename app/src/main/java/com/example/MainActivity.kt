package com.example

import android.media.AudioManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.BackgroundMusicManager
import com.example.audio.LocalYooziVoice
import com.example.audio.YooziVoiceManager
import com.example.audio.configureAppCheck
import com.example.ui.navigation.PanjomestanRoot
import com.example.ui.theme.PanjomestanTheme
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels {
        val container = (application as PanjomestanApp).container
        MainViewModel.Factory(container.repository, container.wordPressRepository)
    }
    private lateinit var musicManager: BackgroundMusicManager
    private lateinit var voiceManager: YooziVoiceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        volumeControlStream = AudioManager.STREAM_MUSIC
        musicManager = BackgroundMusicManager(this)
        voiceManager = YooziVoiceManager(this) { speaking ->
            musicManager.setDucked(speaking)
        }
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            LaunchedEffect(uiState.profile.soundEnabled) {
                musicManager.setEnabled(uiState.profile.soundEnabled)
                voiceManager.setEnabled(uiState.profile.soundEnabled)
            }
            CompositionLocalProvider(LocalYooziVoice provides voiceManager) {
                PanjomestanTheme(largeText = uiState.profile.largeTextEnabled) {
                    PanjomestanRoot(uiState = uiState, viewModel = viewModel)
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        viewModel.syncDailyStreak()
        musicManager.onForeground()
    }

    override fun onStop() {
        voiceManager.stop()
        musicManager.onBackground()
        super.onStop()
    }

    override fun onDestroy() {
        voiceManager.release()
        musicManager.release()
        super.onDestroy()
    }
}
