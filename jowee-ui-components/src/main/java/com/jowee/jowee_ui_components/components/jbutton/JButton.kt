package com.jowee.jowee_ui_components.components.jbutton

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jowee.jowee_ui_components.theme.core.JStyle
import com.jowee.jowee_ui_components.theme.dimentions.JDimensions
import com.jowee.jowee_ui_components.theme.core.JTheme
import com.jowee.jowee_ui_components.theme.typography.JTypography

@Composable
fun JButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: JStyle? = null
) {
    val effectiveStyle = style ?: JTheme.style

    val background = JButtonDefaults.background(effectiveStyle)
    val textColor = JButtonDefaults.textPrimary(effectiveStyle)
    val border = JButtonDefaults.border(effectiveStyle)

    Button(
        onClick = onClick,
        modifier = modifier.defaultMinSize(
            minHeight = JDimensions.ButtonHeight
        ),
        enabled = enabled,
        shape = RoundedCornerShape(
            JDimensions.ButtonCornerRadius
        ),
        border = BorderStroke(1.dp, border),
        colors = ButtonDefaults.buttonColors(
            containerColor = background,
            contentColor = textColor,
            disabledContainerColor = Color.Gray,
            disabledContentColor = Color.LightGray
        )
    ) {
        Text(
            text = text,
            style = JTypography.Button
        )
    }
}