package com.example.flashcardApp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.presentation.components.ButtonType
import com.example.flashcardApp.presentation.components.CustomButton
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CustomButtonTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun customButton_displaysTextAndExecutesOnClick() {
        var clicked = false
        val label = "Click Me"

        rule.setContent {
            CustomButton(
                text = label,
                clickButton = { clicked = true }
            )
        }

        rule.onNodeWithText(label).assertIsDisplayed().performClick()
        assertTrue(clicked)
    }

    @Test
    fun customButton_respectsEnabledState() {
        var clicked = false
        val label = "Disabled Button"

        rule.setContent {
            CustomButton(
                text = label,
                clickButton = { clicked = true },
                enabled = false
            )
        }

        rule.onNodeWithText(label).assertIsNotEnabled().performClick()
        assertTrue(!clicked)
    }

    @Test
    fun customButton_rendersDifferentTypes() {
        // This test ensures the composable can be rendered with all enum types without crashing
        rule.setContent {
            CustomButton(text = "Primary", clickButton = {}, buttonType = ButtonType.PRIMARY)
            CustomButton(text = "Secondary", clickButton = {}, buttonType = ButtonType.SECONDARY)
            CustomButton(text = "Destructive", clickButton = {}, buttonType = ButtonType.DESTRUCTIVE)
            CustomButton(text = "Answer", clickButton = {}, buttonType = ButtonType.ANSWER, selected = true)
        }

        rule.onNodeWithText("Primary").assertIsDisplayed()
        rule.onNodeWithText("Secondary").assertIsDisplayed()
        rule.onNodeWithText("Destructive").assertIsDisplayed()
        rule.onNodeWithText("Answer").assertIsDisplayed()
    }
}
