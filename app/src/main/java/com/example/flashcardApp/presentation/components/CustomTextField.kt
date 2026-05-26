package com.example.flashcardApp.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomTextField(modifier: Modifier = Modifier,
                    hintText: String,
                    text: String,
                    isPasswordField: Boolean = false,
                    onValueChange: (String) -> Unit,
                    errorMessage: String,
                    errorPresent: Boolean,
                    minimumNumberOfLines: Int = 1,
                    maximumNumberOfLines: Int = 1
){
    Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = onValueChange,
            isError = errorPresent,
            singleLine = false,
            minLines = minimumNumberOfLines,
            maxLines = maximumNumberOfLines,
            label = { Text(hintText) },
            visualTransformation =  if (isPasswordField) PasswordVisualTransformation('*')
                                    else VisualTransformation.None,
            keyboardOptions = if (isPasswordField) {
                KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    autoCorrectEnabled = false
                )
            } else {
                KeyboardOptions.Default
            },
            modifier = modifier.fillMaxWidth()
        )
        Text(
            modifier = Modifier.padding(start = 16.dp, top = 4.dp),
            text =  if (errorPresent) errorMessage else "",
            fontSize = 14.sp,
            color = Color.Red,
        )
    }
}
