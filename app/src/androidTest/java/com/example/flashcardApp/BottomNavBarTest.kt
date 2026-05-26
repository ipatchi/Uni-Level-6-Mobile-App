package com.example.flashcardApp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.navigation.NavScreen
import com.example.flashcardApp.presentation.components.BottomNavBar
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BottomNavBarTest {

    @get:Rule
    val rule = createComposeRule()

    @Test
    fun bottomNavBar_studentRole_showsHomeAndAdd() {
        rule.setContent {
            val navController = rememberNavController()
            BottomNavBar(userRole = UserRole.STUDENT, navController = navController)
        }

        // NavigationBarItem usually merges its children's semantics
        rule.onNodeWithText(NavScreen.HOME.route).assertIsDisplayed()
        rule.onNodeWithText(NavScreen.ADD.route).assertIsDisplayed()
        rule.onNodeWithText(NavScreen.EXIT.route).assertIsDisplayed()
        
        rule.onNodeWithText(NavScreen.TEACHER_HOME.route).assertDoesNotExist()
    }

    @Test
    fun bottomNavBar_teacherRole_showsTeacherHome() {
        rule.setContent {
            val navController = rememberNavController()
            BottomNavBar(userRole = UserRole.TEACHER, navController = navController)
        }

        rule.onNodeWithText(NavScreen.TEACHER_HOME.route).assertIsDisplayed()
        rule.onNodeWithText(NavScreen.EXIT.route).assertIsDisplayed()

        rule.onNodeWithText(NavScreen.HOME.route).assertDoesNotExist()
        rule.onNodeWithText(NavScreen.ADD.route).assertDoesNotExist()
    }
}
