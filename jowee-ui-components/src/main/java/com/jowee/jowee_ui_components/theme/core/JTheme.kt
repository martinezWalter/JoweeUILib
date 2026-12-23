package com.jowee.jowee_ui_components.theme.core

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

private val LocalJowiStyle = staticCompositionLocalOf {
    JStyle.Denim
}

object JTheme {

    val style: JStyle
        @Composable
        get() = LocalJowiStyle.current

    @Composable
    fun Provide(
        style: JStyle = JStyle.Denim,
        content: @Composable () -> Unit
    ) {
        CompositionLocalProvider(
            LocalJowiStyle provides style,
            content = content
        )
    }
}