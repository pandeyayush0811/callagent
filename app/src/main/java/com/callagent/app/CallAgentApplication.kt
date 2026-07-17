package com.callagent.app

import android.app.Application

/**
 * Application entry point. Kept deliberately lean in Phase 0 —
 * the bubble foreground service (Phase 2) and contact cache (Phase 4)
 * will be initialized here in later phases.
 */
class CallAgentApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        // Phase 2+: create notification channel for the foreground service.
        // Phase 4+: warm the in-memory contact cache.
    }
}
