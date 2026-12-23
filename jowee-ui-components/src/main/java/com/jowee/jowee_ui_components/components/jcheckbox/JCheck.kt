package com.jowee.jowee_ui_components.components.jcheckbox

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import com.jowee.jowee_ui_components.components.jbutton.JButtonDefaults
import com.jowee.jowee_ui_components.theme.core.JStyle
import com.jowee.jowee_ui_components.theme.core.JTheme
import com.jowee.jowee_ui_components.theme.typography.JTypography


@Composable
fun JCheck(
    text: String,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    checked: Boolean = false,
    enabled: Boolean = true,
    style: JStyle? = null
) {
    val effectiveStyle = style ?: JTheme.style

    val background = JButtonDefaults.background(effectiveStyle)
    val textColor = JButtonDefaults.textPrimary(effectiveStyle)
    val border = JButtonDefaults.border(effectiveStyle)

    var isChecked by rememberSaveable {
        mutableStateOf(checked)
    }

    // Sincroniza el estado si cambia desde el exterior
    LaunchedEffect(checked) {
        isChecked = checked
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .toggleable(
                value = isChecked,
                enabled = enabled,
                role = Role.Checkbox,
                onValueChange = { newValue ->
                    isChecked = newValue
                    onCheckedChange(newValue)
                }
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = isChecked,
            onCheckedChange = null,
            enabled = enabled,
            colors = CheckboxDefaults.colors(
                checkedColor = background,
                uncheckedColor = border,
                checkmarkColor = textColor,
                disabledCheckedColor = Color.Gray,
                disabledUncheckedColor = Color.LightGray
            )
        )

        Text(
            text = text,
            color = Color.Gray,
            style = JTypography.Button
        )
    }
}
