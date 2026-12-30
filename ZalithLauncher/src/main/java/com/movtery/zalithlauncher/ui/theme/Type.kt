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

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily

// To use a pixel font, change only this line
private val CosmicFont: FontFamily = FontFamily.Monospace

private val base = Typography()

val AppTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = CosmicFont),
    displayMedium = base.displayMedium.copy(fontFamily = CosmicFont),
    displaySmall = base.displaySmall.copy(fontFamily = CosmicFont),
    headlineLarge = base.headlineLarge.copy(fontFamily = CosmicFont),
    headlineMedium = base.headlineMedium.copy(fontFamily = CosmicFont),
    headlineSmall = base.headlineSmall.copy(fontFamily = CosmicFont),
    titleLarge = base.titleLarge.copy(fontFamily = CosmicFont),
    titleMedium = base.titleMedium.copy(fontFamily = CosmicFont),
    titleSmall = base.titleSmall.copy(fontFamily = CosmicFont),
    bodyLarge = base.bodyLarge.copy(fontFamily = CosmicFont),
    bodyMedium = base.bodyMedium.copy(fontFamily = CosmicFont),
    bodySmall = base.bodySmall.copy(fontFamily = CosmicFont),
    labelLarge = base.labelLarge.copy(fontFamily = CosmicFont),
    labelMedium = base.labelMedium.copy(fontFamily = CosmicFont),
    labelSmall = base.labelSmall.copy(fontFamily = CosmicFont),
)
