package com.training.bookapp.app

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource

import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.compose_multiplatform
import com.training.bookapp.Greeting
import com.training.bookapp.book.presentation.book_list.BookListScreen
import com.training.bookapp.book.presentation.book_list.BookListScreenRoot
import com.training.bookapp.book.presentation.book_list.BookListViewModel
import com.training.bookapp.design_system.BookAppTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    BookAppTheme {
        val viewModel = remember { BookListViewModel() }
        BookListScreenRoot(
            viewModel = viewModel,
            onBookClick = {})
    }
}