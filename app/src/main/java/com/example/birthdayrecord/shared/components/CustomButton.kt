package com.example.birthdayrecord.shared.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

enum class ButtonColor {
    PRIMARY,
    SECONDARY,
    TERCIARY
}

@Composable
fun CustomButton(
    text : String,
    onClick : () -> Unit,
    buttonColor: ButtonColor = ButtonColor.PRIMARY,
    disabled : Boolean = false
) {
    var colors : ButtonColors
    when(buttonColor) {
        ButtonColor.PRIMARY -> colors = ButtonColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.primary,
            disabledContainerColor = MaterialTheme.colorScheme.errorContainer,
            disabledContentColor = MaterialTheme.colorScheme.error
        )
        ButtonColor.SECONDARY -> colors = ButtonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.secondary,
            disabledContainerColor = MaterialTheme.colorScheme.errorContainer,
            disabledContentColor = MaterialTheme.colorScheme.error
        )
        ButtonColor.TERCIARY -> colors = ButtonColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.tertiary,
            disabledContainerColor = MaterialTheme.colorScheme.errorContainer,
            disabledContentColor = MaterialTheme.colorScheme.error
        )
    }
    Button(
        enabled = !disabled,
        onClick = onClick,
        colors = colors,
        modifier = Modifier.fillMaxWidth()

    ) {
        Text(text)
    }
}