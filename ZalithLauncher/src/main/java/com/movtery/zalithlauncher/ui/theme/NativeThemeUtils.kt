/*
 * Cosmic Launcher
 * Modified from Zalith Launcher 2
 * Copyright (C) 2025-2026 MovTery <movtery228@qq.com> and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/gpl-3.0.txt>.
 */

package com.movtery.zalithlauncher.ui.theme

import android.content.Context
import android.content.ContextWrapper
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.drawable.RippleDrawable
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.movtery.zalithlauncher.setting.LauncherSettings
import com.movtery.zalithlauncher.setting.enums.DarkMode
import com.movtery.zalithlauncher.ui.base.FullScreenAppCompatActivity

data class NativeColorScheme(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiary: Color,
    val onTertiary: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val outlineVariant: Color,
    val inverseSurface: Color,
    val inverseOnSurface: Color,
    val inversePrimary: Color,
    val surfaceDim: Color,
    val surfaceBright: Color,
    val surfaceContainerLowest: Color,
    val surfaceContainerLow: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
)

/**
 * 判断当前是否为暗色主题
 */
fun isDarkTheme(context: Context): Boolean {
    return when (LauncherSettings.launcherDarkMode.flow.value) {
        DarkMode.Enable -> true
        DarkMode.Disable -> false
        DarkMode.FollowSystem -> {
            val nightModeFlags = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
            nightModeFlags == Configuration.UI_MODE_NIGHT_YES
        }
    }
}

/**
 * Cosmic Launcher: fixed Purple + Black + White scheme (same values as Color.kt)
 */
fun getColorScheme(context: Context): NativeColorScheme {
    return if (isDarkTheme(context)) cosmicDark else cosmicLight
}

private val cosmicDark = NativeColorScheme(
    primary = Color(0xFFB388FF),
    onPrimary = Color(0xFF1E0052),
    primaryContainer = Color(0xFF5B21B6),
    onPrimaryContainer = Color(0xFFFFFFFF),
    secondary = Color(0xFFCDB8FF),
    onSecondary = Color(0xFF2A1656),
    secondaryContainer = Color(0xFF3B2467),
    onSecondaryContainer = Color(0xFFEFE6FF),
    tertiary = Color(0xFFE1A6FF),
    onTertiary = Color(0xFF3D0058),
    tertiaryContainer = Color(0xFF6A1B8A),
    onTertiaryContainer = Color(0xFFFFFFFF),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF000000),
    onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF000000),
    onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF2B2138),
    onSurfaceVariant = Color(0xFFD6CBE6),
    outline = Color(0xFF9A8DB0),
    outlineVariant = Color(0xFF463A59),
    inverseSurface = Color(0xFFFFFFFF),
    inverseOnSurface = Color(0xFF1A1224),
    inversePrimary = Color(0xFF6A1FD0),
    surfaceDim = Color(0xFF000000),
    surfaceBright = Color(0xFF352B45),
    surfaceContainerLowest = Color(0xFF000000),
    surfaceContainerLow = Color(0xFF0C0812),
    surfaceContainer = Color(0xFF130D1C),
    surfaceContainerHigh = Color(0xFF1C1429),
    surfaceContainerHighest = Color(0xFF261C36),
)

private val cosmicLight = NativeColorScheme(
    primary = Color(0xFF6A1FD0),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE9DDFF),
    onPrimaryContainer = Color(0xFF22005D),
    secondary = Color(0xFF5E4B8B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFEADDFF),
    onSecondaryContainer = Color(0xFF1D0B45),
    tertiary = Color(0xFF8E24AA),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF7D8FF),
    onTertiaryContainer = Color(0xFF320046),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF0D0814),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0D0814),
    surfaceVariant = Color(0xFFEDE4FA),
    onSurfaceVariant = Color(0xFF494057),
    outline = Color(0xFF7A6F8C),
    outlineVariant = Color(0xFFCFC2E0),
    inverseSurface = Color(0xFF1A1224),
    inverseOnSurface = Color(0xFFFFFFFF),
    inversePrimary = Color(0xFFB388FF),
    surfaceDim = Color(0xFFDED7E8),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFAF6FF),
    surfaceContainer = Color(0xFFF4EEFD),
    surfaceContainerHigh = Color(0xFFEEE6FA),
    surfaceContainerHighest = Color(0xFFE8DEF7),
)

fun MaterialAlertDialogBuilder.createThemed(): AlertDialog {
    val colors = getColorScheme(context)
    background?.setTint(colors.surfaceContainerHigh.toArgb())

    fun Button.applyThemeColors(
        colors: NativeColorScheme,
    ) {
        val contentColor = colors.primary.toArgb()
        val rippleColor = colors.secondaryContainer.copy(alpha = 0.5f).toArgb()

        this@applyThemeColors.setTextColor(contentColor)
        if (this is MaterialButton) {
            this@applyThemeColors.rippleColor = ColorStateList.valueOf(rippleColor)
        } else {
            (this@applyThemeColors.background as? RippleDrawable)?.setColor(ColorStateList.valueOf(rippleColor))
        }
    }

    return create().apply {
        context.findFullScreenActivity()?.let { activity ->
            val dialogWindow = window ?: return@apply
            val detach = activity.attachDialogWindow(dialogWindow)
            setOnDismissListener { detach() }
        }
        setOnShowListener {
            findViewById<TextView>(androidx.appcompat.R.id.alertTitle)?.setTextColor(colors.onSurface.toArgb())
            findViewById<TextView>(android.R.id.message)?.setTextColor(colors.onSurfaceVariant.toArgb())
            getButton(AlertDialog.BUTTON_POSITIVE)?.applyThemeColors(colors)
            getButton(AlertDialog.BUTTON_NEGATIVE)?.applyThemeColors(colors)
            getButton(AlertDialog.BUTTON_NEUTRAL)?.applyThemeColors(colors)
        }
    }
}

private tailrec fun Context.findFullScreenActivity(): FullScreenAppCompatActivity? = when (this) {
    is FullScreenAppCompatActivity -> this
    is ContextWrapper -> baseContext.findFullScreenActivity()
    else -> null
}

fun MaterialAlertDialogBuilder.showThemed(): AlertDialog {
    return createThemed().also { it.show() }
}
