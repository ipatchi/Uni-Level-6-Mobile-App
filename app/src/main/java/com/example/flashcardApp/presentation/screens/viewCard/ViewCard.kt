package com.example.flashcardApp.presentation.screens.viewCard

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.flashcardApp.data.card.CardType
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.studySession.StudySession
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.presentation.components.BottomNavBar
import com.example.flashcardApp.presentation.components.ButtonType
import com.example.flashcardApp.presentation.components.CustomButton
import com.example.flashcardApp.presentation.components.SmallSpacer
import com.example.flashcardApp.presentation.screens.viewCard.components.FlashcardLayout
import com.example.flashcardApp.presentation.screens.viewCard.components.MultiChoiceLayout
import com.example.flashcardApp.presentation.screens.viewCard.components.QuestionCardLayout

@Composable
fun ViewCard(
    modifier: Modifier = Modifier,
    titleText: String,
    vm: ViewCardViewModel = hiltViewModel(),
    selectedCard: Card,
    studySession: StudySession,
    returnToHomeScreen: () -> Unit,
    userRole: UserRole,
    navController: NavHostController,
) {
    val cardType = selectedCard.cardType;
    val uiState = vm.uiState;
    var offSetY by remember { mutableStateOf(0f) }

    LaunchedEffect(selectedCard) {
        vm.getCard(selectedCard)
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            BottomNavBar(userRole, navController = navController)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectVerticalDragGestures(
                        onVerticalDrag = { change, dragAmount ->
                            change.consume()
                            offSetY += dragAmount
                        },
                        onDragEnd = {
                            if (offSetY < -150) {
                                if (studySession.nextCardExists()) studySession.moveToNextCard()
                            } else if (offSetY > 150) {
                                if (studySession.prevCardExists()) studySession.moveToPrevCard()
                            }
                            offSetY = 0f
                        },
                        onDragCancel = {
                            offSetY = 0f
                        }
                    )
                },
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = titleText,
                textAlign = TextAlign.Center,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
            )

            SmallSpacer()
            Column(
                modifier = Modifier.widthIn(max=600.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when (cardType) {
                    CardType.FLASH_CARD -> FlashcardLayout(
                        card = selectedCard
                    )
                    CardType.QUESTION_CARD-> QuestionCardLayout(
                        card = selectedCard,
                        guessText = uiState.guessText,
                        onGuessTextChange = {vm.onChangeGuess(it)},
                        onMakeGuessClick = {vm.onMakeGuess()},
                        isGuessCorrect = uiState.isGuessCorrect,
                        showGuessOutcome = uiState.showGuessOutcome
                    )
                    CardType.MULTIPLE_CHOICE_CARD -> MultiChoiceLayout(
                        card = selectedCard,
                        selectedOption = uiState.selectedOption,
                        onOptionSelected = {vm.onOptionSelect(it)},
                        options = uiState.multipleChoiceOptions,
                        isGuessCorrect = uiState.isGuessCorrect,
                        showGuessOutcome = uiState.showGuessOutcome,
                        onMakeGuess = {vm.onMakeGuess()}
                    )
                }
            }

            SmallSpacer()
            CustomButton(
                text = if (studySession.nextCardExists()) "Next Card" else "Back to Home",
                clickButton = {
                    if (studySession.nextCardExists()) {
                        studySession.moveToNextCard()
                    } else {
                        returnToHomeScreen()
                    }
                },
                buttonType = ButtonType.SECONDARY

            )
        }
    }
}



