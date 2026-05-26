package com.example.flashcardApp.data.card

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardDao @Inject constructor(private val firestore: FirebaseFirestore
) {
    private val cardCollection = firestore.collection("cards")

    suspend fun add(card: Card) {
        val newDocRef = cardCollection.document()
        val cardWithId = card.copy(uid = newDocRef.id)
        newDocRef.set(cardWithId).await()
    }

    suspend fun update(card: Card) {
        cardCollection.document(card.uid).set(card).await()
    }

    suspend fun delete(cardId: String) {
        val cardRef = cardCollection.document(cardId)
        for (attempt in cardRef.collection("attemptsAtCard").get().await()) {
            attempt.reference.delete().await()
        }
        cardRef.delete().await()
    }

    fun getAll(): Flow<List<Card>> {
        return cardCollection.snapshots()
            .map { snapshot ->
                snapshot.toObjects(Card::class.java)
            }.catch { e ->
                emit(emptyList())
            }
    }

    suspend fun getById(id: String): Card? {
        val snapshot = cardCollection.document(id).get().await()
        return if (snapshot.exists()) {
            snapshot.toObject(Card::class.java)
        } else {
            null
        }
    }

    fun getAllByUserId(id: String) : Flow<List<Card>> {
        return cardCollection.whereEqualTo("createdByUserId", id)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(Card::class.java)
            }.catch { e ->
                emit(emptyList())
            }
    }

    suspend fun logAttemptAtCard(cardId: String, attempt: AttemptForCard) {
        cardCollection.document(cardId)
            .collection("attemptForCard")
            .add(attempt)
            .await()
    }

    suspend fun getAllAttemptsForCard(cardId: String): List<AttemptForCard> {
        return cardCollection.document(cardId)
            .collection("attemptForCard")
            .get()
            .await()
            .toObjects(AttemptForCard::class.java)
    }
}