package com.training.bookapp.book.presentation.book_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.training.bookapp.book.domain.Book
import com.training.bookapp.book.domain.BookRepository
import com.training.bookapp.core.domain.onError
import com.training.bookapp.core.domain.onSuccess
import com.training.bookapp.core.presentation.toUiText
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookListViewModel(
    val bookRepository: BookRepository
) : ViewModel() {
    var cachedBooks: List<Book> = emptyList()
    var searchJob: Job? = null
    private var observeFavoriteJob: Job? = null
    
    private val _state = MutableStateFlow(BookListState())
    val state = _state
        .onStart {
            if (cachedBooks.isEmpty()) {
                observeSearchQuery()
            }
            observeFavoriteBooks()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = BookListState()
        )
    
    private fun observeFavoriteBooks() {
        observeFavoriteJob?.cancel()
        observeFavoriteJob = bookRepository
            .getFavoriteBooks()
            .onEach { favoriteBooks ->
                _state.update {
                    it.copy(
                        favouritesList = favoriteBooks
                    )
                }
            }
            .launchIn(viewModelScope)
    }
    
    fun onAction(action: BookListAction) {
        when (action) {
            is BookListAction.OnBookClick -> {}
            is BookListAction.OnSearchQueryChange -> onSearchQueryChange(action.query)
            is BookListAction.OnTabSelected -> onTabSelected(action.index)
        }
    }
    
    private fun onTabSelected(index: Int) {
        _state.update { it.copy(selectedTabIndex = index) }
    }
    
    private fun onSearchQueryChange(query: String) {
        _state.update {
            it.copy(searchQuery = query)
        }
    }
    
    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() {
        state.map{ it.searchQuery }
            .distinctUntilChanged()
            .debounce(500L)
            .onEach { query ->
                when {
                    query.isBlank() -> {
                        _state.update {
                            it.copy(
                                error = null,
                                searchResult = cachedBooks
                            )
                        }
                    }
                    
                    query.length >= 2 -> {
                        searchJob?.cancel()
                        searchJob = searchBooks(query)
                    }
                }
            }
            .launchIn(viewModelScope)
    }
    
    private fun searchBooks(query: String) = viewModelScope.launch {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        bookRepository
            .searchBooks(query)
            .onSuccess { searchResults ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = null,
                        searchResult = searchResults
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        searchResult = emptyList(),
                        isLoading = false,
                        error = error.toUiText()
                    )
                }
            }
    }
}