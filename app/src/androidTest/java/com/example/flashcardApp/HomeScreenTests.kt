package com.example.flashcardApp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardRepo
import com.example.flashcardApp.data.card.CardType
import com.example.flashcardApp.data.user.UserRole
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.flow.flowOf
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.whenever
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class HomeScreenTests {

    @Inject
    lateinit var cardRepo: CardRepo

    @Inject
    lateinit var authRepo: AuthRepo

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    var rule = createAndroidComposeRule<HiltTestActivity>()

    private val testCards = listOf(
        Card(uid = "1", question = "Question 1", answer = "A1", cardType = CardType.FLASH_CARD),
        Card(uid = "2", question = "Question 2", answer = "A2", cardType = CardType.QUESTION_CARD)
    )

    @Before
    fun setUp() {
        hiltRule.inject()
        whenever(authRepo.getUserId()).thenReturn("user123")
        whenever(cardRepo.findByUserId("user123")).thenReturn(flowOf(testCards))
    }

    @Test
    fun homeScreen_displaysCards() {
        rule.setContent {
            com.example.flashcardApp.presentation.screens.home.HomeScreen(
                text = "My Cards",
                userRole = UserRole.STUDENT,
                navController = androidx.navigation.compose.rememberNavController(),
                selectCardFromList = { _, _ -> },
                onClickGoToViewScreen = {}
            )
        }

        rule.onNodeWithText("My Cards").assertIsDisplayed()
        rule.onNodeWithText("Question 1").assertIsDisplayed()
        rule.onNodeWithText("Question 2").assertIsDisplayed()
    }

    @Test
    fun homeScreen_clickingItem_triggersNavigation() {
        var navigated = false
        rule.setContent {
            com.example.flashcardApp.presentation.screens.home.HomeScreen(
                text = "My Cards",
                userRole = UserRole.STUDENT,
                navController = androidx.navigation.compose.rememberNavController(),
                selectCardFromList = { _, _ -> },
                onClickGoToViewScreen = { navigated = true }
            )
        }

        rule.onNodeWithText("Question 1").performClick()
        assert(navigated)
    }
}
