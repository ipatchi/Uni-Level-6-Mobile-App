package com.example.flashcardApp.data.card

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class AttemptForCard(
    @DocumentId
    val uid: String = "",
    val details: String = "",
    val createdById: String = "",
    val creatorName: String = "", //useful for displaying name of creator in lists
    @ServerTimestamp
    val createdAt: Date? = null
){
    override fun toString(): String {
        val created = if (createdAt != null) {
            SimpleDateFormat("dd/MM/yy HH:mm", Locale.getDefault()).format(createdAt)
        } else {
            "Just now"
        }
        return "Attempted at: $created by $creatorName \n $details"
    }
}
