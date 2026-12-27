package com.example.audio

import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.BuildConfig
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.recaptcha.RecaptchaAppCheckProviderFactory

private const val TAG = "AppCheckInit"

private const val DEBUG_TOKEN_EXTRA = "FIREBASE_APPCHECK_DEBUG_TOKEN"
private const val DEBUG_STORE_PREFIX = "com.google.firebase.appcheck.debug.store."
private const val DEBUG_SECRET_KEY = "com.google.firebase.appcheck.debug.DEBUG_SECRET"
private const val RECAPTCHA_SITE_KEY_RES = "recaptcha_site_key"

private val FIREBASE_INIT_LOCK = Any()
private val REQUIRED_GOOGLE_SERVICES_STRINGS = listOf(
    "google_app_id",
    "google_api_key",
    "project_id"
)

sealed interface FirebaseInitResult {
    data class Ready(val app: FirebaseApp) : FirebaseInitResult
    data class Failed(val message: String, val cause: Throwable? = null) : FirebaseInitResult
}

/**
 * Ensures the default [FirebaseApp] is initialized safely using the generated google-services
 * resources before Firebase App Check or Firebase AI Logic are accessed.
 * Never suppresses missing-config errors; returns a diagnostic [FirebaseInitResult.Failed].
 */
fun ensureFirebaseInitialized(context: Context): FirebaseInitResult = synchronized(FIREBASE_INIT_LOCK) {
    val appContext = context.applicationContext ?: context
    return try {
        val existing = FirebaseApp.getApps(appContext)
            .firstOrNull { it.name == FirebaseApp.DEFAULT_APP_NAME }
        if (existing != null) {
            return FirebaseInitResult.Ready(existing)
        }

        val options = FirebaseOptions.fromResource(appContext)
        if (options == null) {
            val missing = REQUIRED_GOOGLE_SERVICES_STRINGS.filter { resName ->
                val resId = appContext.resources.getIdentifier(resName, "string", appContext.packageName)
                resId == 0 || appContext.getString(resId).isBlank()
            }
            val missingLabel = if (missing.isNotEmpty()) missing.joinToString(", ") else "google_app_id/google_api_key/project_id"
            val msg = "تنظیمات Firebase در فایل APK پیدا نشد (منابع گمشده: $missingLabel). " +
                "مطمئن شو app/google-services.json برای بسته ${appContext.packageName} در بیلد موجود است."
            Log.e(TAG, "FirebaseOptions.fromResource returned null. Missing resources: $missingLabel (package=${appContext.packageName})")
            return FirebaseInitResult.Failed(msg)
        }

        val initialized = FirebaseApp.initializeApp(appContext, options)
        if (initialized == null) {
            val msg = "مقداردهی اولیه FirebaseApp ناموفق بود (initializeApp مقدار null برگرداند)."
            Log.e(TAG, "FirebaseApp.initializeApp returned null despite non-null FirebaseOptions (projectId=${options.projectId}).")
            return FirebaseInitResult.Failed(msg)
        }

        Log.d(TAG, "Default FirebaseApp initialized successfully (projectId=${initialized.options.projectId}).")
        FirebaseInitResult.Ready(initialized)
    } catch (e: Exception) {
        val msg = "خطا در راه‌اندازی Firebase: ${e.message ?: e::class.java.simpleName}"
        Log.e(TAG, "Failed to initialize default FirebaseApp", e)
        FirebaseInitResult.Failed(msg, e)
    }
}

/**
 * Configures Firebase App Check before any UI or Firebase operation runs.
 * Must be called from MainActivity.onCreate() with the launch Intent so debug tokens
 * supplied via FIREBASE_APPCHECK_DEBUG_TOKEN are persisted synchronously before AI calls.
 */
fun configureAppCheck(context: Context, intent: Intent?) {
    val initResult = ensureFirebaseInitialized(context)
    if (initResult is FirebaseInitResult.Failed) {
        Log.e(TAG, "Cannot configure Firebase App Check: ${initResult.message}", initResult.cause)
        return
    }
    val firebaseApp = (initResult as FirebaseInitResult.Ready).app
    val appContext = context.applicationContext ?: context

    try {
        if (BuildConfig.DEBUG) {
            val debugToken = intent?.getStringExtra(DEBUG_TOKEN_EXTRA)
            if (!debugToken.isNullOrEmpty()) {
                val persistenceKey = firebaseApp.persistenceKey
                val prefs = appContext.getSharedPreferences(
                    "$DEBUG_STORE_PREFIX$persistenceKey",
                    Context.MODE_PRIVATE
                )
                // Synchronous commit() avoids race conditions with DebugAppCheckProviderFactory init.
                prefs.edit()
                    .putString(DEBUG_SECRET_KEY, debugToken)
                    .commit()
                Log.d(TAG, "App Check debug secret configured successfully.")
            } else {
                Log.w(TAG, "No debug token found in Intent extra.")
            }

            FirebaseAppCheck.getInstance(firebaseApp).installAppCheckProviderFactory(
                DebugAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "DebugAppCheckProviderFactory installed.")
        } else {
            val resId = appContext.resources.getIdentifier(
                RECAPTCHA_SITE_KEY_RES,
                "string",
                appContext.packageName
            )
            if (resId != 0) {
                val siteKey = appContext.getString(resId)
                if (siteKey.isNotBlank()) {
                    FirebaseAppCheck.getInstance(firebaseApp).installAppCheckProviderFactory(
                        RecaptchaAppCheckProviderFactory.getInstance(siteKey)
                    )
                    Log.d(TAG, "RecaptchaAppCheckProviderFactory installed.")
                } else {
                    Log.e(TAG, "recaptcha_site_key resource string is blank.")
                }
            } else {
                Log.e(TAG, "recaptcha_site_key string resource not found in package.")
            }
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to initialize Firebase App Check", e)
    }
}
