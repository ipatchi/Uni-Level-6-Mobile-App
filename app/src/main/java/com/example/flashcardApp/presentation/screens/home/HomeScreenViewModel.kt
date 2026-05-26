package com.example.flashcardApp.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flashcardApp.data.AuthRepo
import com.example.flashcardApp.data.card.Card
import com.example.flashcardApp.data.card.CardRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val auth: AuthRepo,
    private val cardRepo: CardRepo
) : ViewModel(){
    val userId = auth.getUserId() ?: throw Exception("User ID not found after sign-in")

    val items: StateFlow<List<Card>> = cardRepo.findByUserId(userId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    var selectedCard: Card?= null
}