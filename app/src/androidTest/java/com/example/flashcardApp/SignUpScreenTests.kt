package com.example.flashcardApp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.Response
import com.example.flashcardApp.data.user.UserRepo
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class SignUpScreenTests {

    @Inject
    lateinit var authRepo: AuthRepo

    @Inject
    lateinit var userRepo: UserRepo

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    var rule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
        // Navigate to Sign Up screen from Login
        rule.onNodeWithText(rule.activity.getString(R.string.sign_up_button)).performClick()
    }

    @Test
    fun checkInitialStateOfSignUpPage() {
        val signUpPage = hasContentDescription(rule.activity.getString(R.string.sign_up_screen))
        rule.onNode(signUpPage).assertExists()
        
        rule.onNodeWithText(rule.activity.getString(R.string.first_name_hint)).assertExists()
        rule.onNodeWithText(rule.activity.getString(R.string.surname_hint)).assertExists()
        rule.onNodeWithText(rule.activity.getString(R.string.email)).assertExists()
        rule.onNodeWithText(rule.activity.getString(R.string.password)).assertExists()
        
        rule.onNodeWithText(rule.activity.getString(R.string.submit_button)).assertExists()
        rule.onNodeWithText(rule.activity.getString(R.string.back_button)).assertExists()
    }

    @Test
    fun backButtonNavigatesToLogin() {
        rule.onNodeWithText(rule.activity.getString(R.string.back_button)).performClick()
        val loginPage = hasContentDescription(rule.activity.getString(R.string.login_screen))
        rule.onNode(loginPage).assertExists()
    }

    @Test
    fun validationErrorsAppearForInvalidInput() {
        rule.onNodeWithText(rule.activity.getString(R.string.email)).performTextInput("invalid-email")
        rule.onNodeWithText(rule.activity.getString(R.string.email_error_message)).assertIsDisplayed()
        
        rule.onNodeWithText(rule.activity.getString(R.string.submit_button)).assertIsNotEnabled()
    }

    @Test
    fun successfulSignUpTriggersVerificationMessage() {
        val email = "test@example.com"
        val pwd = "password123"
        
        runBlocking {
            whenever(authRepo.signUpWithEmailAndPassword(email, pwd)).thenReturn(Response.NotConfirmed)
            whenever(authRepo.sendEmailVerification()).thenReturn(Response.Success)
            whenever(authRepo.getUserId()).thenReturn("user123")
            whenever(userRepo.createUserProfile(any())).thenReturn(Response.Success)
        }

        rule.onNodeWithText(rule.activity.getString(R.string.first_name_hint)).performTextInput("John")
        rule.onNodeWithText(rule.activity.getString(R.string.surname_hint)).performTextInput("Doe")
        rule.onNodeWithText(rule.activity.getString(R.string.email)).performTextInput(email)
        rule.onNodeWithText(rule.activity.getString(R.string.password)).performTextInput(pwd)
        
        rule.onNodeWithText(rule.activity.getString(R.string.submit_button)).performClick()

        // Verify the success snackbar message defined in SignUpViewModel
        rule.onNodeWithText("Confirm details via email", substring = true).assertIsDisplayed()
    }
}
