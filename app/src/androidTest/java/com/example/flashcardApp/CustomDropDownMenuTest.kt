package com.example.flashcardApp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.presentation.components.CustomDropDownMenu
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CustomDropDownMenuTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun customDropDownMenu_displaysTitleAndSelectedValue() {
        val title = "Select Option"
        val selected = "Option 1"

        rule.setContent {
            CustomDropDownMenu(
                dropDownTitle = title,
                options = listOf("Option 1", "Option 2"),
                selectedValue = selected,
                onChange = {},
                functionToDisplayItems = { it }
            )
        }

        rule.onNodeWithText(title).assertIsDisplayed()
        rule.onNodeWithText(selected).assertIsDisplayed()
    }

    @Test
    fun customDropDownMenu_showsOptionsOnClick() {
        val options = listOf("Option 1", "Option 2")
        var selectedValue by mutableStateOf(options[0])

        rule.setContent {
            CustomDropDownMenu(
                dropDownTitle = "Title",
                options = options,
                selectedValue = selectedValue,
                onChange = { selectedValue = it },
                functionToDisplayItems = { it }
            )
        }

        // Click the field to expand. The field contains the selectedValue.
        // Use a matcher that finds the editable text field specifically if possible, 
        // or just accept that there might be multiple nodes and pick one that's clickable.
        rule.onNode(hasText(options[0]) and hasClickAction()).performClick()

        // After clicking, the menu opens. 'Option 1' might appear twice (field + menu).
        // 'Option 2' should definitely appear now.
        rule.onNodeWithText(options[1]).assertIsDisplayed()
    }

    @Test
    fun customDropDownMenu_updatesValueOnOptionSelected() {
        val options = listOf("Option 1", "Option 2")
        var selectedValue by mutableStateOf(options[0])

        rule.setContent {
            CustomDropDownMenu(
                dropDownTitle = "Title",
                options = options,
                selectedValue = selectedValue,
                onChange = { selectedValue = it },
                functionToDisplayItems = { it }
            )
        }

        // Expand
        rule.onNode(hasText(options[0]) and hasClickAction()).performClick()
        
        // Select second option
        rule.onNodeWithText(options[1]).performClick()

        // Check if selected value updated in the field
        rule.onNodeWithText(options[1]).assertIsDisplayed()
    }
}
