package com.callagent.app.ui.theme

import androidx.compose.ui.graphics.Color

// Exact palette from 04_UIUX_Spec §2 — do not introduce off-spec colors.
val BluePrimary = Color(0xFF2563EB)     // Buttons, active states, bubble idle
val GreenSuccess = Color(0xFF16A34A)    // Call confirmed / high-confidence match
val AmberWarning = Color(0xFFD97706)    // Ambiguous match, needs confirmation
val RedError = Color(0xFFDC2626)        // Permission denied, no match found

val BackgroundLight = Color(0xFFFFFFFF)
val BackgroundDark = Color(0xFF121212)

val TextPrimaryLight = Color(0xFF111827)
val TextPrimaryDark = Color(0xFFF3F4F6)
val TextSecondary = Color(0xFF6B7280)   // Subtitles, hints
