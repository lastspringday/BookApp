package com.training.bookapp.book.presentation.book_details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.training.bookapp.app.Route
import com.training.bookapp.book.domain.BookRepository
import com.training.bookapp.core.domain.onSuccess
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookDetailsViewModel(
    private val bookRepository: BookRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private val bookId = savedStateHandle.toRoute<Route.BookDetail>().id
    
    private val _state = MutableStateFlow(BookDetailsState())
    val state = _state
        .onStart {
            fetchBookDescription()
            observeIsFavorite()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = BookDetailsState()
        )
    
    fun observeIsFavorite() {
        bookRepository.isBookFavorite(bookId)
            .onEach { isFavorite ->
                _state.update { it.copy(isFavorite = isFavorite) }
            }
            .launchIn(viewModelScope)
    }
    
    fun onAction(action: BookDetailsAction) {
        when (action) {
            is BookDetailsAction.OnBackClick -> Unit
            is BookDetailsAction.OnFavoriteClick -> {
                viewModelScope.launch {
                   if (_state.value.isFavorite) {
                       bookRepository.unmarkAsFavorite(bookId)
                   } else {
                       state.value.book?.let { book ->
                           bookRepository.markAsFavorite(book)
                       }
                   }
                }
            }
            is BookDetailsAction.OnSelectedBookChange -> {
                _state.value = _state.value.copy(book = action.book)
            }
        }
    }
    
    private fun fetchBookDescription() {
        viewModelScope.launch {
            bookRepository.getBookDetails(bookId)
                .onSuccess { description ->
                    _state.update { it.copy(
                        book = it.book?.copy(
                            description = description
                        ),
                        isLoading = false
                    ) }
                }
        }
    }
    
}