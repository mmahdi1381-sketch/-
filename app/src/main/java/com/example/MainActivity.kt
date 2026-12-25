package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.BackgroundMusicManager
import com.example.ui.navigation.PanjomestanRoot
import com.example.ui.theme.PanjomestanTheme
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels {
        MainViewModel.Factory((application as PanjomestanApp).container.repository)
    }
    private lateinit var musicManager: BackgroundMusicManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        musicManager = BackgroundMusicManager(this)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            LaunchedEffect(uiState.profile.soundEnabled) {
                musicManager.setEnabled(uiState.profile.soundEnabled)
            }
            PanjomestanTheme(largeText = uiState.profile.largeTextEnabled) {
                PanjomestanRoot(uiState = uiState, viewModel = viewModel)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        musicManager.onForeground()
    }

    override fun onStop() {
        musicManager.onBackground()
        super.onStop()
    }

    override fun onDestroy() {
        musicManager.release()
        super.onDestroy()
    }
}
