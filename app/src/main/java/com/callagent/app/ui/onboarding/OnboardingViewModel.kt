package com.callagent.app.ui.onboarding

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.callagent.app.data.settings.SettingsRepository
import kotlinx.coroutines.launch

/**
 * Phase 0 placeholder — Phase 1 replaces this with the real sequential
 * permission-request flow (state per permission card, denial handling).
 */
class OnboardingViewModel(application: Application) : AndroidViewModel(application) {

    private val settingsRepository = SettingsRepository(application)

    fun completeOnboarding(onComplete: () -> Unit) {
        viewModelScope.launch {
            settingsRepository.setOnboardingComplete(true)
            onComplete()
        }
    }
}
