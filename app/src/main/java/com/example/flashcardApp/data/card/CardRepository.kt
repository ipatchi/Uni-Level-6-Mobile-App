package com.example.flashcardApp.data.card

import com.example.flashcardApp.data.Repository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface CardRepo : Repository<Card> {
    suspend fun logAttemptAtCard(cardId: String, attempt: AttemptForCard)
    suspend fun getAllAttemptsForCard(cardId: String): List<AttemptForCard>
    fun findByUserId(id: String): Flow<List<Card>>

}
class CardRepository @Inject constructor(
    private val dao: CardDao
) : CardRepo {

    override suspend fun logAttemptAtCard(cardId: String, attempt: AttemptForCard)
        = dao.logAttemptAtCard(cardId, attempt)

    override suspend fun getAllAttemptsForCard(cardId: String): List<AttemptForCard>
        = dao.getAllAttemptsForCard(cardId)

    override suspend fun delete(id: String) = dao.delete(id)
    override suspend fun insert(item: Card) = dao.add(item)
    override suspend fun update(item: Card) = dao.update(item)

    override fun findAll(): Flow<List<Card>> = dao.getAll()
    override suspend fun findById(id: String): Card? = dao.getById(id)
    override fun findByUserId(id: String): Flow<List<Card>> = dao.getAllByUserId(id)
}


