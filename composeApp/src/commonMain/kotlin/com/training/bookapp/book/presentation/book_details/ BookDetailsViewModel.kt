package com.training.bookapp.book.presentation.book_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class BookDetailsViewModel : ViewModel() {
    
    private var hasLoadedInitialData = false
    
    private val _state = MutableStateFlow(BookDetailsState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                /** Load initial data here **/
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = BookDetailsState()
        )
    
    fun onAction(action: BookDetailsAction) {
        when (action) {
            is BookDetailsAction.OnBackClick -> Unit
            is BookDetailsAction.OnFavoriteClick -> Unit
            is BookDetailsAction.OnSelectedBookChange -> {
                _state.value = _state.value.copy(book = action.book)
            }
        }
    }
    
}