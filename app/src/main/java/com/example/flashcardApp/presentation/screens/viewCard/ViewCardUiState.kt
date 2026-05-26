package com.example.flashcardApp.presentation.screens.viewCard

import com.example.flashcardApp.data.card.Card

data class ViewCardUiState(
    var card: Card = Card(),
    var guessText: String = "",
    var isGuessCorrect: Boolean = false,
    var showGuessOutcome: Boolean = false,

    var multipleChoiceOptions: List<String> = emptyList(),
    var selectedOption: String = "",


) {
    fun isCardAnswerValid(): Boolean {
        return card.answer.isNotBlank()
    }

}