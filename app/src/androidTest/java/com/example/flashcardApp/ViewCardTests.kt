package com.example.flashcardApp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardType
import com.example.flashcardApp.data.studySession.StudySession
import com.example.flashcardApp.data.user.UserRole
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ViewCardTests {

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    var rule = createAndroidComposeRule<HiltTestActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun viewCard_flashCardLayout_showsQuestion() {
        val flashCard = Card(
            question = "What is Kotlin?",
            answer = "A language",
            cardType = CardType.FLASH_CARD
        )
        
        rule.setContent {
            com.example.flashcardApp.presentation.screens.viewCard.ViewCard(
                titleText = "Study",
                selectedCard = flashCard,
                studySession = StudySession(listOf(flashCard)),
                returnToHomeScreen = {},
                userRole = UserRole.STUDENT,
                navController = androidx.navigation.compose.rememberNavController()
            )
        }

        rule.onNodeWithText("What is Kotlin?").assertIsDisplayed()
    }

    @Test
    fun viewCard_questionCardLayout_handlesGuess() {
        val questionCard = Card(
            question = "2 + 2?",
            answer = "4",
            cardType = CardType.QUESTION_CARD
        )
        
        rule.setContent {
            com.example.flashcardApp.presentation.screens.viewCard.ViewCard(
                titleText = "Study",
                selectedCard = questionCard,
                studySession = StudySession(listOf(questionCard)),
                returnToHomeScreen = {},
                userRole = UserRole.STUDENT,
                navController = androidx.navigation.compose.rememberNavController()
            )
        }

        // Match button vs text field
        val buttonMatcher = hasText("Make Guess") and hasClickAction() and !hasSetTextAction()
        val textFieldMatcher = hasText("Make Guess") and hasSetTextAction()

        rule.onNode(textFieldMatcher).performTextInput("4")
        rule.onNode(buttonMatcher).performClick()
        
        rule.onNodeWithText("Correct!", substring = true).assertIsDisplayed()
    }
}
