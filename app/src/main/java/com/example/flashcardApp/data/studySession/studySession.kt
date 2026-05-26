package com.example.flashcardApp.data.studySession

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import com.example.flashcardApp.data.card.Card

data class StudySession(
    val cards:List<Card>,
    val initialIndex: Int = 0
) {
    var currentIndex by mutableIntStateOf(initialIndex)

    val currentCard: Card
        get() = cards[currentIndex]

    fun nextCardExists(): Boolean = currentIndex < cards.size - 1
    fun prevCardExists(): Boolean = currentIndex > 0

    fun moveToNextCard() {
        if (nextCardExists()) currentIndex++
    }

    fun moveToPrevCard() {
        if (prevCardExists()) currentIndex--
    }

}
