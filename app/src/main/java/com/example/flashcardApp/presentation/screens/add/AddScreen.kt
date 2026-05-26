package com.example.flashcardApp.presentation.screens.add

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.flashcardApp.data.user.UserRole
import com.example.flashcardApp.presentation.components.BottomNavBar
import com.example.flashcardApp.presentation.components.CustomButton
import com.example.flashcardApp.presentation.components.CustomDropDownMenu
import com.example.flashcardApp.presentation.components.CustomTextField
import com.example.flashcardApp.presentation.components.HeavySpacer
import com.example.flashcardApp.presentation.components.SmallSpacer

@Composable
fun AddScreen(
    modifier: Modifier = Modifier,
    text: String,
    vm: AddScreenViewModel = hiltViewModel(),
    userRole: UserRole,
    navController: NavHostController,
) {
    val keyboard = LocalSoftwareKeyboardController.current

    Scaffold(
        modifier = modifier,
        bottomBar = {
            BottomNavBar(userRole, navController = navController)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()

                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
        ) {
            Text(
                text = text,
                textAlign = TextAlign.Center,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
            )
            HeavySpacer()

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 10.dp,
                color = MaterialTheme.colorScheme.surface,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CustomTextField(text = vm.uiState.question,
                        onValueChange = { vm.onChange(question = it) },
                        errorMessage = stringResource(R.string.question_error_message),
                        errorPresent = vm.uiState.questionIsInvalid(),
                        isPasswordField = false,
                        hintText = stringResource(R.string.question_hint)
                    )

                    SmallSpacer()
                    CustomTextField(text = vm.uiState.answer,
                        onValueChange = { vm.onChange(answer = it) },
                        errorMessage = stringResource(R.string.answer_error_message),
                        errorPresent = vm.uiState.answerIsInvalid(),
                        isPasswordField = false,
                        hintText = stringResource(R.string.answer_hint),
                        maximumNumberOfLines = 5
                    )

                    SmallSpacer()
                    CustomDropDownMenu(
                        dropDownTitle = "Card Type",
                        options = CardType.entries,
                        selectedValue = vm.uiState.cardType.displayName(),
                        functionToDisplayItems = { it.displayName() },
                        onChange = { vm.onChange(cardType = it) },
                    )

                    SmallSpacer()
                    CustomButton(text = stringResource(R.string.submit_button),
                        clickButton = {
                            keyboard?.hide()
                            vm.addTicket()
                        },
                        enabled = vm.uiState.isValid()
                    )
                }
            }
            HeavySpacer()
        }
    }
}