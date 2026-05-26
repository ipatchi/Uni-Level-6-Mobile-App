package com.example.flashcardApp.presentation.screens.viewCard.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ListItemDefaults.contentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.presentation.components.ButtonType
import com.example.flashcardApp.presentation.components.CustomButton
import com.example.flashcardApp.presentation.components.SmallSpacer

@Composable
fun MultiChoiceLayout(
    card: Card,
    selectedOption: String,
    onOptionSelected: (String) -> Unit,
    options: List<String>,
    isGuessCorrect: Boolean,
    showGuessOutcome: Boolean,
    onMakeGuess: () -> Unit,
)
    {
        //Question Card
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
            }
        }
        SmallSpacer()

        //Show each option
        options.chunked(2).forEach {rowOption ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ){
                rowOption.forEach { option ->
                    val isSelected = option == selectedOption
                    CustomButton(
                        text = option,
                        modifier = Modifier.weight(1f).aspectRatio(2f).padding(),
                        selected = isSelected,
                        buttonType = ButtonType.ANSWER,
                        clickButton = { onOptionSelected(option) }
                    )
                }
                if (rowOption.size < 2) {
                    Spacer(Modifier.weight(1f))
                }
            }

        }
        SmallSpacer()

        //Submit the guess
        CustomButton(
            text = "Submit Guess",
            enabled = selectedOption.isNotEmpty(),
            clickButton = onMakeGuess
        )

        //Show whether guess was correct or not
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