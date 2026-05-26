package com.example.flashcardApp.presentation.screens.editCard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.flashcardApp.R
import com.example.flashcardApp.data.card.CardType
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.presentation.components.BottomNavBar
import com.example.flashcardApp.presentation.components.CustomButton
import com.example.flashcardApp.presentation.components.CustomDropDownMenu
import com.example.flashcardApp.presentation.components.CustomTextField
import com.example.flashcardApp.presentation.components.HeavySpacer
import com.example.flashcardApp.presentation.components.SmallSpacer
import kotlin.math.max

@Composable
fun EditCard(modifier: Modifier = Modifier,
             titleText: String,
             vm: EditCardViewModel = hiltViewModel(),
             selectedCard: Card,
             returnToHomeScreen: () -> Unit,
             userRole: UserRole,
             navController: NavHostController,
) {
    val keyboard = LocalSoftwareKeyboardController.current

    LaunchedEffect(selectedCard) {
        vm.getTicket(selectedCard)
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            BottomNavBar(userRole, navController = navController)
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .padding(padding)
                .padding(horizontal = 24.dp)
                .background(MaterialTheme.colorScheme.background),
            horizontalAlignment = Alignment.CenterHorizontally,
        )
            {
            Text(
                text = titleText,
                textAlign = TextAlign.Center,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
            )
            HeavySpacer()


            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 10.dp,
                color = MaterialTheme.colorScheme.surface,
            )
            {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                )
                {
                    CustomTextField(
                        hintText = stringResource(R.string.edit_question_text),
                        text = vm.uiState.card.question,
                        onValueChange = { vm.onChangeCardQuestion(question = it) },
                        errorMessage = "Please enter valid question",
                        errorPresent = !vm.uiState.isCardQuestionValid()
                    )

                    CustomTextField(
                        hintText = stringResource(R.string.edit_answer_text),
                        text = vm.uiState.card.answer,
                        onValueChange = { vm.onChangeCardAnswer(answer = it) },
                        errorMessage = "Please enter valid answer",
                        errorPresent = !vm.uiState.isCardAnswerValid()
                    )

                    CustomDropDownMenu(
                        dropDownTitle = "Card Type",
                        options = CardType.entries,
                        selectedValue = vm.uiState.card.cardType.displayName(),
                        functionToDisplayItems = { it.displayName() },
                        onChange = { vm.onChangeCardType(cardType = it) }
                    )


                    SmallSpacer()
                    CustomButton(
                        text = stringResource(R.string.save_changes_to_card_button),
                        clickButton = {
                            keyboard?.hide()
                            vm.updateCard()
                            returnToHomeScreen()
                        },
                        enabled = vm.uiState.isCardAnswerValid()
                    )

                    SmallSpacer()
                    Text(
                        text = "Attempts",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 120.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        vm.attemptsForSelectedCard.forEach { item ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = item.toString(),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
            HeavySpacer()
        }
    }
}
