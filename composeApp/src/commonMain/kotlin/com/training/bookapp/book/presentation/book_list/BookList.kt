package com.training.bookapp.book.presentation.book_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.training.bookapp.book.domain.Book
import com.training.bookapp.book.presentation.book_list.components.BookListItem
import com.training.bookapp.book.presentation.book_list.components.BookSearchBar
import com.training.bookapp.design_system.BookAppTheme
import com.training.bookapp.design_system.DarkBlue
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BookListScreenRoot(
    viewModel: BookListViewModel = koinViewModel(),
    onBookClick: (Book) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    
    BookListScreen(
        state = state,
        onAction = { action ->
            when(action) {
                is BookListAction.OnBookClick -> onBookClick(action.book)
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
fun BookListScreen(
    state: BookListState,
    onAction: (BookListAction) -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    Column( modifier = Modifier
        .fillMaxSize()
        .statusBarsPadding()
        .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally) {
        
        BookSearchBar(
            query = state.searchQuery,
            onQueryChange = { query ->
                onAction(BookListAction.OnSearchQueryChange(query))
            },
            onImeSearch = {
                keyboardController?.hide()
            },
            modifier = Modifier
                .widthIn(max = 400.dp)
                .fillMaxWidth()
                .padding(16.dp)
        )
        BookListItem(
            book = Book(
                title = "Harry Potter",
                authors = listOf("J.K. Rowling"),
                imageUrl = "https://edit.org/images/cat/book-covers-big-2019101610.jpg",
                languages = listOf("English"),
                description = "Harry Potter is a series of seven fantasy novels written by British author J. K. Rowling.",
                firstPublishedYear = "1997",
                averageRaiting = 4.5,
                ratingsCount = 1000,
                numPages = 300,
                numEditions = 10,
                id = "1"
            ),
            onClick = {},
            modifier = Modifier
        )
    }

}

@Preview
@Composable
private fun Preview() {
    BookAppTheme {
        BookListScreen(
            state = BookListState(),
            onAction = {}
        )
    }
}