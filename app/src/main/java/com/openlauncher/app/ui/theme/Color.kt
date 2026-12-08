package com.openlauncher.app.ui.theme

import androidx.compose.ui.graphics.Color
import com.openlauncher.app.R

val Black       = Color(0xFF000000)
val White       = Color(0xFFFFFFFF)
val DimSurface  = Color(0xFF0D0D0D)
val CardSurface = Color(0xFF141414)
val DividerGray = Color(0xFF2A2A2A)
val TextMuted   = Color(0xFF888888)

// Preset accent colours
val AccentBlack = Color(0xFF000000)
val AccentWhite = Color(0xFFFFFFFF)
val AccentBlue  = Color(0xFF2979FF)
val AccentGreen = Color(0xFF00E676)
val AccentAmber = Color(0xFFFFAB00)
val AccentRed   = Color(0xFFFF1744)

val accentPresets      = listOf(AccentBlack, AccentWhite, AccentBlue, AccentGreen, AccentAmber, AccentRed)
// @StringRes ids, same order as accentPresets; resolved in ColorPickerDialog
val accentPresetLabelRes = listOf(
    R.string.color_preset_black,
    R.string.color_preset_white,
    R.string.color_preset_blue,
    R.string.color_preset_green,
    R.string.color_preset_amber,
    R.string.color_preset_red
)
