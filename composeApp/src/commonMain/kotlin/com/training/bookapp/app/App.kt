package com.training.bookapp.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.training.bookapp.book.presentation.book_list.BookListScreenRoot
import com.training.bookapp.book.presentation.book_list.BookListViewModel
import com.training.bookapp.design_system.BookAppTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    BookAppTheme {
        BookListScreenRoot(
            viewModel = koinViewModel<BookListViewModel>(),
            onBookClick = {})
    }
}