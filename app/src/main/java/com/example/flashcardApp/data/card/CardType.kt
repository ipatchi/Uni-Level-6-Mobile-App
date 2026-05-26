package com.example.flashcardApp.data.card

import androidx.compose.ui.graphics.Color

enum class CardType(val color: Color) {
    QUESTION_CARD(Color(0xFFAFD3AF)),
    MULTIPLE_CHOICE_CARD(Color(0xFF86D5D9)),
    FLASH_CARD(Color(0xFFFFDDAB));



    fun displayName(): String {
        return this.name.replace("_", " ")
                        .lowercase()
                        .replaceFirstChar { it.uppercase() }
    }
}