package com.callagent.app.ui.splash

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.callagent.app.core.permissions.PermissionUtils
import com.callagent.app.data.settings.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/** Routing decision produced by the splash screen. */
enum class SplashDestination { LOADING, ONBOARDING, HOME }

/**
 * Implements the AppFlow §2 routing rule:
 * first time (or any permission since revoked) → Onboarding; otherwise → Home.
 */
class SplashViewModel(application: Application) : AndroidViewModel(application) {

    private val settingsRepository = SettingsRepository(application)

    private val _destination = MutableStateFlow(SplashDestination.LOADING)
    val destination: StateFlow<SplashDestination> = _destination.asStateFlow()

    init {
        viewModelScope.launch {
            val onboardingDone = settingsRepository.onboardingComplete.first()
            val permissionsOk =
                PermissionUtils.allCorePermissionsGranted(getApplication())

            _destination.value =
                if (onboardingDone && permissionsOk) SplashDestination.HOME
                else SplashDestination.ONBOARDING
        }
    }
}
