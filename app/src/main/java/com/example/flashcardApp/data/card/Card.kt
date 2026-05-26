package com.example.flashcardApp.data.card

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Card(
    @DocumentId
    val uid: String = "",
    val question: String = "",
    val answer: String = "",
    val cardType: CardType = CardType.FLASH_CARD,
    val createdByUserId: String = "",
    @ServerTimestamp
    val createdAt: Date? = null,
){
    override fun toString(): String {
        val cardType = cardType.displayName()

        return "$question\nType: $cardType"
    }
}