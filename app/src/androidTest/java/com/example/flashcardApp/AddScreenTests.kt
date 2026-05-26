package com.example.flashcardApp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.card.CardRepo
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.presentation.screens.add.AddScreen
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class AddScreenTests {

    @Inject
    lateinit var authRepo: AuthRepo

    @Inject
    lateinit var cardRepo: CardRepo

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    var rule = createAndroidComposeRule<HiltTestActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
        whenever(authRepo.getUserId()).thenReturn("user123")
    }

    @Test
    fun addScreen_initialState_submitButtonDisabled() {
        rule.setContent {
            AddScreen(
                text = "Add Card",
                userRole = UserRole.STUDENT,
                navController = rememberNavController()
            )
        }
        
        rule.onNodeWithText("Add Card").assertIsDisplayed()
        rule.onNode(hasText("Submit") and hasClickAction()).assertIsNotEnabled()
    }

    @Test
    fun addScreen_validation_enablesButtonWhenFieldsFilled() {
        rule.setContent {
            AddScreen(
                text = "Add Card",
                userRole = UserRole.STUDENT,
                navController = rememberNavController()
            )
        }

        rule.onNodeWithText("Question").performTextInput("What is Kotlin?")
        rule.onNode(hasText("Submit") and hasClickAction()).assertIsNotEnabled()

        rule.onNodeWithText("Answer").performTextInput("A programming language.")
        rule.onNode(hasText("Submit") and hasClickAction()).assertIsEnabled()
    }

    @Test
    fun addScreen_submit_callsRepoAndClearsFields() {
        val question = "Test Question"
        val answer = "Test Answer"

        rule.setContent {
            AddScreen(
                text = "Add Card",
                userRole = UserRole.STUDENT,
                navController = rememberNavController()
            )
        }

        rule.onNodeWithText("Question").performTextInput(question)
        rule.onNodeWithText("Answer").performTextInput(answer)
        
        rule.onNode(hasText("Submit") and hasClickAction()).performClick()

        runBlocking {
            verify(cardRepo).insert(any())
        }

        rule.onNodeWithText(question).assertDoesNotExist()
        rule.onNodeWithText(answer).assertDoesNotExist()
    }
}
