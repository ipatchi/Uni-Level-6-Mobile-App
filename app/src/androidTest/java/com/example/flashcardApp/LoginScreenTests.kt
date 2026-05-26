package com.example.flashcardApp

import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.Response
import com.example.flashcardApp.data.card.CardRepo
import com.example.flashcardApp.data.user.UserRepo
import com.example.flashcardApp.data.user.UserRole
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class LoginScreenTests {
    val VALID_PASSWORD = "passwordpassword"
    lateinit var emailAddressTextFieldMatcher: SemanticsMatcher
    lateinit var passwordTextFieldMatcher: SemanticsMatcher
    lateinit var submitButtonMatcher: SemanticsMatcher
    lateinit var forgotPasswordButtonMatcher: SemanticsMatcher
    lateinit var signUpButtonMatcher: SemanticsMatcher

    @Inject
    lateinit var authRepo: AuthRepo

    @Inject
    lateinit var userRepo: UserRepo

    @Inject
    lateinit var cardRepo: CardRepo

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    var rule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
        emailAddressTextFieldMatcher = hasText(rule.activity.getString(R.string.email))
        passwordTextFieldMatcher = hasText(rule.activity.getString(R.string.password))
        submitButtonMatcher = hasText(rule.activity.getString(R.string.submit_button)) and
                hasClickAction()
        forgotPasswordButtonMatcher = hasText(rule.activity.getString(R.string.forgot_password)) and
                hasClickAction()
        signUpButtonMatcher = hasText(rule.activity.getString(R.string.sign_up_button)) and
                hasClickAction()
    }

    fun performFailedLoginTest(
        email: String,
        password: String
    ) {
        val exception = Exception("") //set the message to ""
        runBlocking {
            whenever(authRepo.signInWithEmailAndPassword(email, password))
                .thenReturn(Response.Failure(exception))
        }
    }

    fun performSuccessfulLogin(
        uid: String,
        email: String,
        role: UserRole
    ) {
        val mockUser = mock(FirebaseUser::class.java)
        whenever(mockUser.uid).thenReturn(uid)
        whenever(mockUser.isEmailVerified).thenReturn(true)
        whenever(authRepo.currentUser).thenReturn(mockUser)
        whenever(authRepo.getUserId()).thenReturn(uid)
        
        runBlocking {
            whenever(authRepo.signInWithEmailAndPassword(email, VALID_PASSWORD))
                .thenReturn(Response.Success)
            whenever(userRepo.getUserRole(uid)).thenReturn(role)
        }
        
        whenever(cardRepo.findByUserId(uid)).thenReturn(flowOf(emptyList()))
        whenever(cardRepo.findAll()).thenReturn(flowOf(emptyList()))
        
        rule.onNode(emailAddressTextFieldMatcher).performTextInput(email)
        rule.onNode(passwordTextFieldMatcher).performTextInput(VALID_PASSWORD)
        rule.onNode(submitButtonMatcher).performClick()
    }

    @Test
    fun checkTheInitialStateOfTheLoginPage() {
        val loginPage = hasContentDescription(rule.activity.getString(R.string.login_screen))
        rule.onNode(loginPage).assertExists()
        rule.onNode(submitButtonMatcher).assertExists()
        rule.onNode(forgotPasswordButtonMatcher).assertExists()
        rule.onNode(signUpButtonMatcher).assertExists()
        rule.onNode(emailAddressTextFieldMatcher).assertExists()
        rule.onNode(passwordTextFieldMatcher).assertExists()
    }

    @Test
    fun checkIfNavigatedToTheSignUpPageWhenSignUpButtonClicked() {
        rule.onNode(signUpButtonMatcher).performClick()
        val signUpPage = hasContentDescription(rule.activity.getString(R.string.sign_up_screen))
        rule.onNode(signUpPage).assertExists()
    }

    @Test
    fun providingIncorrectEmailCausesValidationToBeDisplayed() {
        val invalidEmail = "test"
        rule.onNode(emailAddressTextFieldMatcher).performTextInput(invalidEmail)
        rule.onNode(passwordTextFieldMatcher).performTextInput(VALID_PASSWORD)
        rule.onNodeWithText(rule.activity.getString(R.string.email_error_message)).assertIsDisplayed()
        rule.onNode(submitButtonMatcher).assertIsDisplayed().assertIsNotEnabled()
    }

    @Test
    fun providingAValidEmailAndPasswordThatAreNotRegisteredDisplaysAnErrorMessage() {
        val validButUnknownEmail = "someone@email.com"
        val errorMessage = "Unable to sign in:"
        performFailedLoginTest(validButUnknownEmail, VALID_PASSWORD)
        rule.onNode(emailAddressTextFieldMatcher).performTextInput(validButUnknownEmail)
        rule.onNode(passwordTextFieldMatcher).performTextInput(VALID_PASSWORD)
        rule.onNode(submitButtonMatcher).performClick()
        rule.waitUntil(5000) {
            rule.onAllNodesWithText(errorMessage, substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        rule.onNodeWithText(errorMessage, substring = true).assertIsDisplayed()
    }

    @Test
    fun destinationIsTheTeacherHomePageWhenCorrectTeacherEmailAndPasswordAreEntered() {
        performSuccessfulLogin(
            uid = "222",
            email = "teacher@example.com",
            role = UserRole.TEACHER
        )
        rule.onNodeWithText(rule.activity.getString(R.string.teacher_home)).assertIsDisplayed()
    }

    @Test
    fun destinationIsTheStudentHomePageWhenCorrectStudentEmailAndPasswordAreEntered() {
        performSuccessfulLogin(
            uid = "222",
            email = "student@example.com",
            role = UserRole.STUDENT
        )
        rule.onNodeWithText(rule.activity.getString(R.string.student_home)).assertIsDisplayed()
    }
}
