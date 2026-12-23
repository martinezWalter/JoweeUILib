package com.jowee.jowee_ui_components.components.jdropdown

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.jowee.jowee_ui_components.components.jbutton.JButtonDefaults
import com.jowee.jowee_ui_components.theme.dimentions.JDimensions
import com.jowee.jowee_ui_components.theme.core.JStyle
import com.jowee.jowee_ui_components.theme.core.JTheme
import com.jowee.jowee_ui_components.theme.typography.JTypography
import com.jowee.jowee_ui_components.R

@Composable
fun JDropdown(
    options: List<String>,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    selectedOption: String? = null,
    placeholder: String = "Seleccionar",
    enabled: Boolean = true,
    style: JStyle? = null
) {
    val effectiveStyle = style ?: JTheme.style

    val background = JButtonDefaults.background(effectiveStyle)
    val textColor = JButtonDefaults.textPrimary(effectiveStyle)
    val border = JButtonDefaults.border(effectiveStyle)

    var expanded by remember { mutableStateOf(false) }

    var selected by remember {
        mutableStateOf(
            selectedOption ?: ""
        )
    }

    // Sincroniza la selección si cambia desde el exterior.
    LaunchedEffect(selectedOption) {
        if (selectedOption != null) {
            selected = selectedOption
        }
    }

    Box(modifier = modifier) {

        Button(
            onClick = { expanded = true },
            enabled = enabled && options.isNotEmpty(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(
                JDimensions.ButtonCornerRadius
            ),
            border = BorderStroke(1.dp, border),
            colors = ButtonDefaults.buttonColors(
                containerColor = background,
                contentColor = textColor
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selected.ifEmpty { placeholder },
                    style = JTypography.Button
                )

                Spacer(modifier = Modifier.weight(1f))

                Icon(
                    painter = painterResource(R.drawable.j_arrow_drop_down),
                    contentDescription = "Abrir opciones",
                    tint = textColor
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(background)
        ) {
            options.forEach { option ->

                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            color = textColor,
                            style = JTypography.Button
                        )
                    },
                    onClick = {
                        selected = option
                        expanded = false
                        onItemSelected(option)
                    }
                )
            }
        }
    }
}
