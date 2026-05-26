package com.example.flashcardApp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.flashcardApp.R
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.studySession.StudySession
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.presentation.screens.add.AddScreen
import com.example.flashcardApp.presentation.screens.home.HomeScreen
import com.example.flashcardApp.presentation.screens.login.LoginScreen
import com.example.flashcardApp.presentation.screens.editCard.EditCard
import com.example.flashcardApp.presentation.screens.viewCard.ViewCard
import com.example.flashcardApp.presentation.screens.teacherHome.TeacherHomeScreen
import com.example.flashcardApp.presentation.screens.signup.SignUpScreen
import kotlin.system.exitProcess

@Composable
fun NavigationGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    var userRole by remember { mutableStateOf(UserRole.UNKNOWN) }

    var studySession by remember {mutableStateOf<StudySession?>(null)}

    NavHost(navController,
        startDestination = NavScreen.LOGIN.route) {

        composable(NavScreen.LOGIN.route) {
            LoginScreen(
                navigateToSignUpScreen = {
                    navController.navigate(NavScreen.SIGNUP.route)
                },
                navigateToHomeScreen = {
                    if (userRole == UserRole.TEACHER) {
                        navController.navigate(NavScreen.TEACHER_HOME.route)
                    } else if (userRole == UserRole.STUDENT) {
                        navController.navigate(NavScreen.HOME.route)
                    }
                },
                updateRoleForUser = { newUserRole ->
                    userRole = newUserRole
                },
                modifier = modifier
            )
        }

        composable(NavScreen.SIGNUP.route) {
            SignUpScreen(
                navigateBack = {
                    navController.popBackStack()
                },
                modifier = modifier
            )
        }

        composable(NavScreen.HOME.route) {
            HomeScreen(
                modifier = modifier,
                text = stringResource(R.string.student_home),
                userRole = userRole,
                navController = navController,
                onClickGoToViewScreen = {
                    navController.navigate(NavScreen.VIEW_CARD.route)
                },
                selectCardFromList = {clickedCard, allCards ->
                    val index = allCards.indexOf(clickedCard)
                    studySession = StudySession(cards = allCards, initialIndex = index)
                },
                )
        }

        composable(NavScreen.ADD.route) {
            AddScreen(
                modifier = modifier,
                text = stringResource(R.string.add_card),
                userRole = userRole,
                navController = navController,
            )
        }

        composable(NavScreen.TEACHER_HOME.route) {
            TeacherHomeScreen(
                modifier = modifier,
                text = stringResource(R.string.teacher_home),
                userRole = userRole,
                navController = navController,
                selectTicketFromList = { clickedCard ->
                    clickedCard?.let {
                        studySession = StudySession(
                            cards = listOf(clickedCard),
                            initialIndex = 0)
                    }
                },
                onClickGoToEditTicketScreen = {
                    navController.navigate(NavScreen.EDIT_CARD.route)
                }
            )
        }

        composable(NavScreen.EDIT_CARD.route) {
            studySession?.currentCard?.let { card ->
                EditCard(
                    modifier = modifier,
                    titleText = stringResource(R.string.edit_card),
                    selectedCard = card,
                    returnToHomeScreen = {
                        navController.popBackStack()
                    },
                    userRole = userRole,
                    navController = navController
                )
            }

        }

        composable(NavScreen.VIEW_CARD.route) {
            studySession?.let { session ->
                ViewCard(
                    modifier = modifier,
                    titleText = stringResource(R.string.view_card),
                    studySession = session,
                    selectedCard = session.currentCard,
                    returnToHomeScreen = {
                        navController.popBackStack()
                    },
                    userRole = userRole,
                    navController = navController
                )
            }
        }

        composable(NavScreen.EXIT.route) {
            // Need to handle sign out logic - AuthViewModel might be missing or wrongly imported
            // For now, assume it's available or should be handled by the VM of the calling screen.
            // Using a generic approach if possible.
            exitProcess(0)
        }
    }
}