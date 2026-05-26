package com.example.flashcardApp.presentation.screens.viewCard.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ListItemDefaults.contentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.presentation.components.ButtonType
import com.example.flashcardApp.presentation.components.CustomButton
import com.example.flashcardApp.presentation.components.CustomTextField
import com.example.flashcardApp.presentation.components.SmallSpacer

@Composable
fun QuestionCardLayout(
    card: Card,
    guessText: String,
    isGuessCorrect: Boolean,
    showGuessOutcome: Boolean,
    onGuessTextChange: (String) -> Unit,
    onMakeGuessClick: () -> Unit,
)
{
    val keyboard = LocalSoftwareKeyboardController.current

    //QuestionCard
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp, pressedElevation = 2.dp),
        shape = RoundedCornerShape(16.dp),

    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = card.question,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            SmallSpacer()

            //Make guess - when answer not shown
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CustomTextField(
                    hintText = "Make Guess",
                    text = guessText,
                    errorMessage = "",
                    onValueChange = onGuessTextChange,
                    errorPresent = false
                )
                SmallSpacer()
                CustomButton(
                    text = "Make Guess",
                    clickButton = {
                        onMakeGuessClick()
                        keyboard?.hide()
                    },
                    buttonType = ButtonType.PRIMARY
                )
                SmallSpacer()

                //Outcome of guess
                AnimatedVisibility(visible = showGuessOutcome) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth().fillMaxWidth()
                                .padding(vertical = 4.dp, horizontal = 8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isGuessCorrect) Color.Green else Color.Red,
                                contentColor = contentColor
                            ),
                            border = CardDefaults.outlinedCardBorder()
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = if (isGuessCorrect) "Correct!" else "Incorrect, Try Again!",
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }

                        }
                    }
                }
            }

        }

    }


}