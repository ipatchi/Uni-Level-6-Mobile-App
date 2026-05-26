package com.example.flashcardApp.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class ButtonType {
    PRIMARY, SECONDARY, DESTRUCTIVE, ANSWER
}

@Composable
fun CustomButton(
    text: String,
    clickButton: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    selected: Boolean = false,
    buttonType: ButtonType = ButtonType.PRIMARY,
) {
    val containerColor = when (buttonType) {
        ButtonType.PRIMARY -> MaterialTheme.colorScheme.primary
        ButtonType.SECONDARY -> Color.Transparent
        ButtonType.DESTRUCTIVE -> MaterialTheme.colorScheme.error
        ButtonType.ANSWER -> if (selected) Color(0xFF90DAE7) else MaterialTheme.colorScheme.surface
    }

    val contentColor = when (buttonType) {
        ButtonType.PRIMARY -> MaterialTheme.colorScheme.onPrimary
        ButtonType.SECONDARY -> MaterialTheme.colorScheme.primary
        ButtonType.DESTRUCTIVE -> MaterialTheme.colorScheme.onError
        ButtonType.ANSWER -> MaterialTheme.colorScheme.onSurface
    }

    val border = if (buttonType == ButtonType.SECONDARY) {
        if (enabled) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f))
    } else  if (buttonType == ButtonType.ANSWER){
        BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
    }
    else {
        null
    }

    Button(
        onClick = clickButton,
        modifier = modifier,
        enabled = enabled,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = if (buttonType == ButtonType.SECONDARY) Color.Transparent else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f),
            disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
        ),
        border = border,
    ) {
        Text(text = text)
    }
}
