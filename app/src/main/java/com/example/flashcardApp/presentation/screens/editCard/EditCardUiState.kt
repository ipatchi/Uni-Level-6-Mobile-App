package com.example.flashcardApp.presentation.screens.editCard

import com.example.flashcardApp.data.card.Card

data class EditCardUiState(
    var card: Card = Card(),
    var attempt: String = ""
) {

    fun isCardAnswerValid(): Boolean {
        return card.answer.isNotBlank()
    }

    fun isCardQuestionValid(): Boolean {
        return card.question.isNotBlank()
    }

}