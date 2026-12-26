package com.example

import android.app.Application
import com.example.data.local.PanjomestanDatabase
import com.example.data.local.UserPreferences
import com.example.data.remote.WordPressRepository
import com.example.data.repository.PanjomestanRepository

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
        container = AppContainer(this)
    }
}
