package com.openlauncher.app.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.openlauncher.app.R
import com.openlauncher.app.data.DefaultShortcutIcon
import com.openlauncher.app.data.ShortcutConfig

/**
 * Label to show for a sidebar shortcut.
 *
 * Unassigned default slots store an English label ("Radio", "Camera"…) in the
 * persisted shortcuts JSON. That stored value is left untouched; it is only
 * swapped for a localized string at display time, and only while it still
 * matches the original default.
 */
@Composable
fun ShortcutConfig.displayLabel(): String {
    if (isDefault && packageName.isEmpty()) {
        val res = when {
            defaultIcon == DefaultShortcutIcon.RADIO  && label == "Radio"  -> R.string.shortcut_default_radio
            defaultIcon == DefaultShortcutIcon.CAMERA && label == "Camera" -> R.string.shortcut_default_camera
            defaultIcon == DefaultShortcutIcon.MUSIC  && label == "Music"  -> R.string.shortcut_default_music
            defaultIcon == DefaultShortcutIcon.PHONE  && label == "Phone"  -> R.string.shortcut_default_phone
            else -> null
        }
        if (res != null) return stringResource(res)
    }
    return label
}
