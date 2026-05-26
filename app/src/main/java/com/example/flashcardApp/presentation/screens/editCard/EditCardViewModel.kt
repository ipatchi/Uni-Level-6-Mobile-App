package com.example.flashcardApp.presentation.screens.editCard

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.card.AttemptForCard
import com.example.flashcardApp.data.card.CardType
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardRepo
import com.example.flashcardApp.data.user.User
import com.example.flashcardApp.data.user.UserRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditCardViewModel @Inject constructor(
    private val auth: AuthRepo,
    private val userRepo: UserRepo,
    private val cardRepo: CardRepo
) : ViewModel() {

    var uiState by mutableStateOf(EditCardUiState())
     private set

    var attemptsForSelectedCard by mutableStateOf<List<AttemptForCard>>(emptyList())
        private set

    var userName: String = ""

    init{
        viewModelScope.launch {
            val user = userRepo.findById(auth.getUserId() ?: "") ?: User()
            userName = "${user.firstName} ${user.surname}"
        }
    }

    fun getTicket(selectedCard: Card){
        uiState = uiState.copy(card = selectedCard) //trigger a UI change
        viewModelScope.launch(errorHandler) {
            attemptsForSelectedCard = cardRepo.getAllAttemptsForCard(selectedCard.uid)
        }
    }
    fun onChangeCardType(cardType: CardType) {
        val updatedCard = uiState.card.copy(cardType = cardType)
        uiState = uiState.copy(card = updatedCard) //trigger a UI change
    }

    fun onChangeCardQuestion(question: String) {
        val updatedCard = uiState.card.copy(question = question)
        uiState = uiState.copy(card = updatedCard) //trigger a UI change
    }

    fun onChangeCardAnswer(answer: String) {
        val updatedCard = uiState.card.copy(answer = answer)
        uiState = uiState.copy(card = updatedCard) //trigger a UI change
    }

    fun updateCard(){
        viewModelScope.launch(errorHandler) {
            cardRepo.update(uiState.card)
        }
    }

    val errorHandler = CoroutineExceptionHandler { _, exception ->
        Log.e("EditCardViewModel", "Update error: ${exception.message}")
    }
}