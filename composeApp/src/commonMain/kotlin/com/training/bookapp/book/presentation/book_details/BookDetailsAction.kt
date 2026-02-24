package com.training.bookapp.book.presentation.book_details

import com.training.bookapp.book.domain.Book

    sealed interface BookDetailsAction {
        data object OnBackClick: BookDetailsAction
        data object OnFavoriteClick: BookDetailsAction
        data class OnSelectedBookChange(val book: Book): BookDetailsAction
    }