package com.example.flashcardApp.presentation.screens.viewCard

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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewCardViewModel @Inject constructor(
    private val auth: AuthRepo,
    private val userRepo: UserRepo,
    private val cardRepo: CardRepo
) : ViewModel() {

    var uiState by mutableStateOf(ViewCardUiState())
     private set

    var attemptsAtCard by mutableStateOf<List<AttemptForCard>>(emptyList())
        private set

    var userName: String = ""

    init{
        viewModelScope.launch {
            val user = userRepo.findById(auth.getUserId() ?: "") ?: User()
            userName = "${user.firstName} ${user.surname}"
        }
    }

    fun getCard(selectedCard: Card){
        viewModelScope.launch(errorHandler) {
            attemptsAtCard = cardRepo.getAllAttemptsForCard(selectedCard.uid)
            if (selectedCard.cardType == CardType.MULTIPLE_CHOICE_CARD) {
                generateMultipleChoiceAnswers()
            }
        }
        uiState = ViewCardUiState(card = selectedCard)
    }

    fun onChangeGuess(guess: String = uiState.guessText ) {
        uiState = uiState.copy(guessText = guess, isGuessCorrect = false, showGuessOutcome = false)
    }

    fun onMakeGuess(){
        val isCorrect = uiState.guessText.equals(uiState.card.answer, ignoreCase = true);
        if (!uiState.showGuessOutcome) logAttempt(uiState.guessText, isCorrect);
        uiState = uiState.copy(isGuessCorrect = isCorrect, showGuessOutcome = true);

    }

    fun logAttempt(guess: String, correct: Boolean) {
        viewModelScope.launch(errorHandler) {
            val newAttempt = AttemptForCard(
                details = "Guess: $guess, Correct: $correct",
                createdById = auth.getUserId() ?: throw Exception("User ID not found"),
                creatorName = userName
            )
            cardRepo.logAttemptAtCard(cardId = uiState.card.uid, attempt = newAttempt)
        }
    }

    fun generateMultipleChoiceAnswers() {
        viewModelScope.launch(errorHandler) {
            val allCards = cardRepo.findAll().first()
            val filteredCardAnswers = allCards
                .filter {it.uid != uiState.card.uid}
                .map{it.answer}
                .shuffled()
                .take(3)
            val options = (filteredCardAnswers + uiState.card.answer).shuffled()
            uiState = uiState.copy(multipleChoiceOptions = options)
        }
    }

    fun onOptionSelect(option: String) {
        uiState = uiState.copy(
            selectedOption = option,
            guessText = option,
            isGuessCorrect = false,
            showGuessOutcome = false)
    }

    val errorHandler = CoroutineExceptionHandler { _, exception ->
        Log.e("ManagerEditTicketViewModel", "Update error: ${exception.message}")
    }
}