package com.example.flashcardApp.presentation.screens.teacherHome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeacherHomeScreenViewModel @Inject constructor(
    private val cardRepo: CardRepo
) : ViewModel(){
    val items: StateFlow<List<Card>> = cardRepo.findAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Companion.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    var selectedCard: Card?= null

    fun deleteCard(){
        viewModelScope.launch {
            cardRepo.delete(selectedCard?.uid ?: "")
        }
    }
}