package com.example.flashcardApp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.presentation.screens.viewCard.components.FlashcardLayout
import com.example.flashcardApp.presentation.screens.viewCard.components.MultiChoiceLayout
import com.example.flashcardApp.presentation.screens.viewCard.components.QuestionCardLayout
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CardLayoutsTest {

    @get:Rule
    val rule = createComposeRule()

    private val testCard = Card(question = "Q", answer = "A")

    @Test
    fun flashcardLayout_flipsCorrectly() {
        rule.setContent { FlashcardLayout(card = testCard) }

        rule.onNodeWithText("Q").assertIsDisplayed()
        rule.onNodeWithText("Flip Card").performClick()
        rule.onNodeWithText("Answer:\nA", substring = true).assertIsDisplayed()
    }

    @Test
    fun questionCardLayout_handlesInput() {
        rule.setContent {
            QuestionCardLayout(
                card = testCard,
                guessText = "",
                isGuessCorrect = false,
                showGuessOutcome = false,
                onGuessTextChange = {},
                onMakeGuessClick = {}
            )
        }

        // Use more specific matchers to avoid ambiguity with the TextField label
        val buttonMatcher = hasText("Make Guess") and hasClickAction() and !hasSetTextAction()
        rule.onNode(buttonMatcher).assertIsDisplayed()
    }

    @Test
    fun multiChoiceLayout_displaysOptions() {
        val options = listOf("Option 1", "Option 2", "Option 3")
        rule.setContent {
            MultiChoiceLayout(
                card = testCard,
                selectedOption = "",
                onOptionSelected = {},
                options = options,
                isGuessCorrect = false,
                showGuessOutcome = false,
                onMakeGuess = {}
            )
        }

        rule.onNodeWithText("Option 1").assertIsDisplayed()
        rule.onNodeWithText("Option 2").assertIsDisplayed()
        rule.onNodeWithText("Option 3").assertIsDisplayed()
    }
}
