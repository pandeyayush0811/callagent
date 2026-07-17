package com.callagent.app.data.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore by preferencesDataStore(name = "app_settings")

/**
 * Persists simple key-value app settings (05_Backend_Schema §2, `app_settings`).
 *
 * Note: backed by Jetpack DataStore rather than Room — DataStore is the
 * recommended store for flat key-value settings and avoids pulling in
 * Room + SQLCipher for a handful of flags. Room remains planned for the
 * `call_history` table in Phase 8.
 *
 * Keys planned for later phases: "llm_fallback_enabled", "language".
 */
class SettingsRepository(private val context: Context) {

    private object Keys {
        val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
    }

    val onboardingComplete: Flow<Boolean> =
        context.settingsDataStore.data.map { prefs ->
            prefs[Keys.ONBOARDING_COMPLETE] ?: false
        }

    suspend fun setOnboardingComplete(complete: Boolean) {
        context.settingsDataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_COMPLETE] = complete
        }
    }
}
