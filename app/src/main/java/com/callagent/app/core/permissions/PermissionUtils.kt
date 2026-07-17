package com.callagent.app.core.permissions

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat

/**
 * Central source of truth for CallAgent's permission model.
 *
 * Order matters: onboarding (Phase 1) will request [runtimePermissions]
 * sequentially in exactly this order, matching 03_AppFlow §2:
 * RECORD_AUDIO → READ_CONTACTS → CALL_PHONE → (overlay) → POST_NOTIFICATIONS.
 */
object PermissionUtils {

    /** Dangerous permissions requested via the standard runtime dialog. */
    val runtimePermissions: Array<String>
        get() = buildList {
            add(Manifest.permission.RECORD_AUDIO)
            add(Manifest.permission.READ_CONTACTS)
            add(Manifest.permission.CALL_PHONE)
            // POST_NOTIFICATIONS is a runtime permission only on API 33+.
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                add(Manifest.permission.POST_NOTIFICATIONS)
            }
        }.toTypedArray()

    fun isGranted(context: Context, permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

    /**
     * SYSTEM_ALERT_WINDOW is special-access: checked via [Settings.canDrawOverlays]
     * and granted through Settings.ACTION_MANAGE_OVERLAY_PERMISSION, not a runtime dialog.
     */
    fun canDrawOverlays(context: Context): Boolean = Settings.canDrawOverlays(context)

    /** True only when every permission the agent needs to function is granted. */
    fun allCorePermissionsGranted(context: Context): Boolean =
        runtimePermissions.all { isGranted(context, it) } && canDrawOverlays(context)
}
