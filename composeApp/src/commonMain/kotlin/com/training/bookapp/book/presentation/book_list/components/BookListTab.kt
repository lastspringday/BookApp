package com.training.bookapp.book.presentation.book_list.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.training.bookapp.book.domain.Book

@Composable
fun BookListTab(
    isLoading: Boolean = false,
    errorMessage: String? = null,
    emptyListMessage: String,
    books: List<Book>,
    booksListState: LazyListState,
    onBookClick: (Book) -> Unit) {
    if(isLoading) {
        CircularProgressIndicator()
    } else {
        when {
            errorMessage != null -> {
                BookListInfo(errorMessage, MaterialTheme.colorScheme.error)
            }
            books.isEmpty() -> {
                BookListInfo(emptyListMessage)
            }
            else -> {
                BookList(
                    books = books,
                    onBookClick = onBookClick,
                    modifier = Modifier.fillMaxSize(),
                    scrollState = booksListState
                )
            }
        }
    }
}