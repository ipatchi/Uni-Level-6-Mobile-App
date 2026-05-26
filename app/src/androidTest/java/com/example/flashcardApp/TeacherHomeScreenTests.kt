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
class TeacherHomeScreenTests {

    @Inject
    lateinit var cardRepo: CardRepo

    @Inject
    lateinit var authRepo: AuthRepo

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    var rule = createAndroidComposeRule<HiltTestActivity>()

    private val testCards = listOf(
        Card(uid = "1", question = "Teacher Q1", answer = "A1", cardType = CardType.FLASH_CARD),
        Card(uid = "2", question = "Teacher Q2", answer = "A2", cardType = CardType.QUESTION_CARD)
    )

    @Before
    fun setUp() {
        hiltRule.inject()
        whenever(authRepo.getUserId()).thenReturn("teacher123")
        whenever(cardRepo.findAll()).thenReturn(flowOf(testCards))
    }

    @Test
    fun teacherHomeScreen_displaysAllCards() {
        rule.setContent {
            com.example.flashcardApp.presentation.screens.teacherHome.TeacherHomeScreen(
                text = "Teacher Dashboard",
                userRole = UserRole.TEACHER,
                navController = androidx.navigation.compose.rememberNavController(),
                selectTicketFromList = {},
                onClickGoToEditTicketScreen = {}
            )
        }

        rule.onNodeWithText("Teacher Dashboard").assertIsDisplayed()
        rule.onNodeWithText("Teacher Q1").assertIsDisplayed()
        rule.onNodeWithText("Teacher Q2").assertIsDisplayed()
    }

    @Test
    fun teacherHomeScreen_deleteClick_showsConfirmationDialog() {
        rule.setContent {
            com.example.flashcardApp.presentation.screens.teacherHome.TeacherHomeScreen(
                text = "Teacher Dashboard",
                userRole = UserRole.TEACHER,
                navController = androidx.navigation.compose.rememberNavController(),
                selectTicketFromList = {},
                onClickGoToEditTicketScreen = {}
            )
        }

        // First select an item to enable the delete button
        rule.onNodeWithText("Teacher Q1").performClick()

        // Click the delete button - use a more specific matcher to avoid potential ambiguity
        rule.onNode(hasText(rule.activity.getString(R.string.delete_card_button)) and hasClickAction()).performClick()

        // Check for dialog content
        rule.onNodeWithText(rule.activity.getString(R.string.confirm_deletion_dialog_heading)).assertIsDisplayed()
        rule.onNodeWithText(rule.activity.getString(R.string.cancel_deletion_button)).assertIsDisplayed()
    }
}
