/*
 * Zalith Launcher 2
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

import androidx.compose.ui.graphics.Color

// Purple + Black + White: same colour for all 7 theme slots
private fun allThemes(hex: Long): ColorTheme {
    val c = Color(hex)
    return ColorTheme(c, c, c, c, c, c, c)
}

val primaryLight = allThemes(0xFF6A1FD0)
val onPrimaryLight = allThemes(0xFFFFFFFF)
val primaryContainerLight = allThemes(0xFFE9DDFF)
val onPrimaryContainerLight = allThemes(0xFF22005D)
val secondaryLight = allThemes(0xFF5E4B8B)
val onSecondaryLight = allThemes(0xFFFFFFFF)
val secondaryContainerLight = allThemes(0xFFEADDFF)
val onSecondaryContainerLight = allThemes(0xFF1D0B45)
val tertiaryLight = allThemes(0xFF8E24AA)
val onTertiaryLight = allThemes(0xFFFFFFFF)
val tertiaryContainerLight = allThemes(0xFFF7D8FF)
val onTertiaryContainerLight = allThemes(0xFF320046)
val errorLight = allThemes(0xFFBA1A1A)
val onErrorLight = allThemes(0xFFFFFFFF)
val errorContainerLight = allThemes(0xFFFFDAD6)
val onErrorContainerLight = allThemes(0xFF410002)
val backgroundLight = allThemes(0xFFFFFFFF)
val onBackgroundLight = allThemes(0xFF0D0814)
val surfaceLight = allThemes(0xFFFFFFFF)
val onSurfaceLight = allThemes(0xFF0D0814)
val surfaceVariantLight = allThemes(0xFFEDE4FA)
val onSurfaceVariantLight = allThemes(0xFF494057)
val outlineLight = allThemes(0xFF7A6F8C)
val outlineVariantLight = allThemes(0xFFCFC2E0)
val scrimLight = allThemes(0xFF000000)
val inverseSurfaceLight = allThemes(0xFF1A1224)
val inverseOnSurfaceLight = allThemes(0xFFFFFFFF)
val inversePrimaryLight = allThemes(0xFFB388FF)
val surfaceDimLight = allThemes(0xFFDED7E8)
val surfaceBrightLight = allThemes(0xFFFFFFFF)
val surfaceContainerLowestLight = allThemes(0xFFFFFFFF)
val surfaceContainerLowLight = allThemes(0xFFFAF6FF)
val surfaceContainerLight = allThemes(0xFFF4EEFD)
val surfaceContainerHighLight = allThemes(0xFFEEE6FA)
val surfaceContainerHighestLight = allThemes(0xFFE8DEF7)

val primaryDark = allThemes(0xFFB388FF)
val onPrimaryDark = allThemes(0xFF1E0052)
val primaryContainerDark = allThemes(0xFF5B21B6)
val onPrimaryContainerDark = allThemes(0xFFFFFFFF)
val secondaryDark = allThemes(0xFFCDB8FF)
val onSecondaryDark = allThemes(0xFF2A1656)
val secondaryContainerDark = allThemes(0xFF3B2467)
val onSecondaryContainerDark = allThemes(0xFFEFE6FF)
val tertiaryDark = allThemes(0xFFE1A6FF)
val onTertiaryDark = allThemes(0xFF3D0058)
val tertiaryContainerDark = allThemes(0xFF6A1B8A)
val onTertiaryContainerDark = allThemes(0xFFFFFFFF)
val errorDark = allThemes(0xFFFFB4AB)
val onErrorDark = allThemes(0xFF690005)
val errorContainerDark = allThemes(0xFF93000A)
val onErrorContainerDark = allThemes(0xFFFFDAD6)
val backgroundDark = allThemes(0xFF000000)
val onBackgroundDark = allThemes(0xFFFFFFFF)
val surfaceDark = allThemes(0xFF000000)
val onSurfaceDark = allThemes(0xFFFFFFFF)
val surfaceVariantDark = allThemes(0xFF2B2138)
val onSurfaceVariantDark = allThemes(0xFFD6CBE6)
val outlineDark = allThemes(0xFF9A8DB0)
val outlineVariantDark = allThemes(0xFF463A59)
val scrimDark = allThemes(0xFF000000)
val inverseSurfaceDark = allThemes(0xFFFFFFFF)
val inverseOnSurfaceDark = allThemes(0xFF1A1224)
val inversePrimaryDark = allThemes(0xFF6A1FD0)
val surfaceDimDark = allThemes(0xFF000000)
val surfaceBrightDark = allThemes(0xFF352B45)
val surfaceContainerLowestDark = allThemes(0xFF000000)
val surfaceContainerLowDark = allThemes(0xFF0C0812)
val surfaceContainerDark = allThemes(0xFF130D1C)
val surfaceContainerHighDark = allThemes(0xFF1C1429)
val surfaceContainerHighestDark = allThemes(0xFF261C36)
