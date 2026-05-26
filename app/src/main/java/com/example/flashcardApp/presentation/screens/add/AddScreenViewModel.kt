package com.example.flashcardApp.presentation.screens.add

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardRepo
import com.example.flashcardApp.data.card.CardType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddScreenViewModel @Inject constructor(
    private val auth: AuthRepo,
    private val cardRepo: CardRepo
) : ViewModel() {
    var uiState by mutableStateOf(AddScreenUiState())

    fun onChange(
        question: String = uiState.question,
        answer: String = uiState.answer,
        cardType: CardType = uiState.cardType

    )
    {
        uiState = uiState.copy(
            question = question,
            answer = answer,
            cardType = cardType
        )
    }

    fun addTicket() {
        val userId = auth.getUserId() ?: throw Exception("User ID not found after sign-in")

        val newCard = Card(
            question = uiState.question,
            answer = uiState.answer,
            cardType = uiState.cardType,
            createdByUserId = userId
        )
        viewModelScope.launch(errorHandler) {
            cardRepo.insert(newCard)
            clear()
        }
    }

    val errorHandler = CoroutineExceptionHandler { _, exception ->
        Log.e("AddScreenViewModel", "Insert error: ${exception.message}")
    }

    private fun clear(){
        uiState = AddScreenUiState() // Reset the contents
    }
}