package com.example.flashcardApp.presentation.screens.add;

import com.example.flashcardApp.data.card.CardType

data class AddScreenUiState(
    var question: String = "",
    var answer: String = "",
    var cardType: CardType = CardType.FLASH_CARD
)
{
    fun answerIsInvalid(): Boolean {
        return answer.isEmpty()
    }

    fun questionIsInvalid(): Boolean {
        return question.isEmpty()
    }

    fun isValid(): Boolean {
        return !answerIsInvalid() && !questionIsInvalid()
    }
}
