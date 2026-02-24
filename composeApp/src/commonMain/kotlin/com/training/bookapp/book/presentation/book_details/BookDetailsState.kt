package com.training.bookapp.book.presentation.book_details

import com.training.bookapp.book.domain.Book

data class BookDetailsState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null
)