package com.example

import android.app.Application
import android.util.Log
import com.example.audio.FirebaseInitResult
import com.example.audio.ensureFirebaseInitialized
import com.example.data.local.PanjomestanDatabase
import com.example.data.local.UserPreferences
import com.example.data.remote.WordPressRepository
import com.example.data.repository.PanjomestanRepository

private const val TAG = "PanjomestanApp"

class AppContainer(application: Application) {
    private val database: PanjomestanDatabase = PanjomestanDatabase.getInstance(application)
    private val preferences: UserPreferences = UserPreferences(application)
    val repository: PanjomestanRepository = PanjomestanRepository(database.dao(), preferences)
    val wordPressRepository: WordPressRepository = WordPressRepository()
}

class PanjomestanApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        // Initialize only default FirebaseApp here; App Check stays in MainActivity.onCreate().
        val firebaseInit = ensureFirebaseInitialized(this)
        if (firebaseInit is FirebaseInitResult.Failed) {
            Log.e(TAG, "Firebase initialization failed in Application.onCreate: ${firebaseInit.message}", firebaseInit.cause)
        }
        container = AppContainer(this)
    }
}
