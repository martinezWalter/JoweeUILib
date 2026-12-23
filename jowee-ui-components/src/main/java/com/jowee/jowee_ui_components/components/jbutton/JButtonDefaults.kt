package com.jowee.jowee_ui_components.components.jbutton

import androidx.compose.ui.graphics.Color
import com.jowee.jowee_ui_components.theme.core.JStyle
import com.jowee.jowee_ui_components.theme.colors.JColorScheme
import com.jowee.jowee_ui_components.theme.colors.JColorSchemes

object JButtonDefaults {

    fun colorScheme(
        style: JStyle
    ): JColorScheme {

        return when (style) {
            JStyle.Denim -> JColorSchemes.Denim
            JStyle.Urban -> JColorSchemes.Urban
        }
    }

    fun primary(style: JStyle): Color =
        colorScheme(style).primary

    fun secondary(style: JStyle): Color =
        colorScheme(style).secondary

    fun tertiary(style: JStyle): Color =
        colorScheme(style).tertiary

    fun background(style: JStyle): Color =
        colorScheme(style).background

    fun surface(style: JStyle): Color =
        colorScheme(style).surface

    fun textPrimary(style: JStyle): Color =
        colorScheme(style).textPrimary

    fun textSecondary(style: JStyle): Color =
        colorScheme(style).textSecondary

    fun accent(style: JStyle): Color =
        colorScheme(style).accent

    fun border(style: JStyle): Color =
        colorScheme(style).border
}