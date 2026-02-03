package com.training.bookapp.book.presentation.book_list

import com.training.bookapp.book.domain.Book
import com.training.bookapp.core.presentation.UiText

data class BookListState(
    val isLoading: Boolean = false,
    val selectedTabIndex: Int = 0,
    val searchQuery: String = "Kortasar",
    val searchResult: List<Book> = emptyList(),
    val favouritesList: List<Book> = emptyList(),
    val selectedBook: Book? = null,
    val error: UiText? = null
)