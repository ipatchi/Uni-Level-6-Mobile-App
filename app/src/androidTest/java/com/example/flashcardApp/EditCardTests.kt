package com.example.flashcardApp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardRepo
import com.example.flashcardApp.data.card.CardType
import com.example.flashcardApp.data.user.UserRepo
import com.example.flashcardApp.data.user.User
import com.example.flashcardApp.data.user.UserRole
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
class EditCardTests {

    @Inject
    lateinit var cardRepo: CardRepo

    @Inject
    lateinit var userRepo: UserRepo

    @Inject
    lateinit var authRepo: AuthRepo

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    var rule = createAndroidComposeRule<HiltTestActivity>()

    private val testCard = Card(
        uid = "card123",
        question = "Original Question",
        answer = "Original Answer",
        cardType = CardType.FLASH_CARD,
        createdByUserId = "user1"
    )

    @Before
    fun setUp() {
        hiltRule.inject()
        runBlocking {
            whenever(cardRepo.getAllAttemptsForCard(any())).thenReturn(emptyList())
            whenever(userRepo.findById(any())).thenReturn(User())
            whenever(authRepo.getUserId()).thenReturn("user1")
        }
    }

    @Test
    fun editCard_displaysInitialData() {
        rule.setContent {
            com.example.flashcardApp.presentation.screens.editCard.EditCard(
                titleText = "Edit Card",
                selectedCard = testCard,
                returnToHomeScreen = {},
                userRole = UserRole.TEACHER,
                navController = androidx.navigation.compose.rememberNavController()
            )
        }

        rule.onNodeWithText("Original Question").assertIsDisplayed()
        rule.onNodeWithText("Original Answer").assertIsDisplayed()
    }

    @Test
    fun editCard_updatesCardOnSave() {
        var returnedHome = false
        rule.setContent {
            com.example.flashcardApp.presentation.screens.editCard.EditCard(
                titleText = "Edit Card",
                selectedCard = testCard,
                returnToHomeScreen = { returnedHome = true },
                userRole = UserRole.TEACHER,
                navController = androidx.navigation.compose.rememberNavController()
            )
        }

        val newQuestion = "Updated Question"
        rule.onNodeWithText("Original Question").performTextReplacement(newQuestion)
        
        rule.onNode(hasText("Save Changes") and hasClickAction()).performClick()

        runBlocking {
            verify(cardRepo).update(any())
        }
        assert(returnedHome)
    }
}
