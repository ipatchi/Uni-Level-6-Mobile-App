package com.example.flashcardApp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.presentation.components.CustomTextField
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CustomTextFieldTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun customTextField_displaysHintAndInputText() {
        val hint = "Enter Username"
        val input = "jdoe"

        rule.setContent {
            CustomTextField(
                hintText = hint,
                text = input,
                onValueChange = {},
                errorMessage = "Error",
                errorPresent = false
            )
        }

        rule.onNodeWithText(hint).assertIsDisplayed()
        rule.onNodeWithText(input).assertIsDisplayed()
    }

    @Test
    fun customTextField_updatesTextOnValueChange() {
        var textState by mutableStateOf("")
        val hint = "Enter Username"

        rule.setContent {
            CustomTextField(
                hintText = hint,
                text = textState,
                onValueChange = { textState = it },
                errorMessage = "Error",
                errorPresent = false
            )
        }

        val input = "new text"
        rule.onNodeWithText(hint).performTextInput(input)
        rule.onNodeWithText(input).assertIsDisplayed()
    }

    @Test
    fun customTextField_showsErrorMessageOnlyWhenErrorPresentIsTrue() {
        val errorMessage = "Invalid input"
        var errorPresent by mutableStateOf(true)

        rule.setContent {
            CustomTextField(
                hintText = "Field",
                text = "",
                onValueChange = {},
                errorMessage = errorMessage,
                errorPresent = errorPresent
            )
        }

        rule.onNodeWithText(errorMessage).assertIsDisplayed()

        // Update state to hide error
        errorPresent = false

        rule.onNodeWithText(errorMessage).assertDoesNotExist()
    }
}
