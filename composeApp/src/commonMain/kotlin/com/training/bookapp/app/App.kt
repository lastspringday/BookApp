package com.training.bookapp.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.training.bookapp.book.presentation.SelectedViewModel
import com.training.bookapp.book.presentation.book_details.BookDetailsAction
import com.training.bookapp.book.presentation.book_details.BookDetailsRoot
import com.training.bookapp.book.presentation.book_details.BookDetailsViewModel
import com.training.bookapp.book.presentation.book_list.BookListScreenRoot
import com.training.bookapp.book.presentation.book_list.BookListViewModel
import com.training.bookapp.design_system.BookAppTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    BookAppTheme {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = Route.BookGraph
        ) {
            navigation<Route.BookGraph>(
                startDestination = Route.BookList
            ) {
                composable<Route.BookList> { entry ->
                    val selectedBookViewModel = entry.sharedKoinViewModel<SelectedViewModel>(navController)
                    LaunchedEffect(true) {
                        selectedBookViewModel.onBookSelected(null)
                    }
                    BookListScreenRoot(
                        viewModel = koinViewModel<BookListViewModel>(),
                        onBookClick = {
                            selectedBookViewModel.onBookSelected(it)
                            navController.navigate(Route.BookDetail(it.id))
                        })
                }
                
                composable<Route.BookDetail> { entry ->
                    val selectedBookViewModel =
                        entry.sharedKoinViewModel<SelectedViewModel>(navController)
                    val viewModel = koinViewModel<BookDetailsViewModel>()
                    val selectedBook by selectedBookViewModel.selectedBook.collectAsStateWithLifecycle()
                    LaunchedEffect(selectedBook) {
                        selectedBook?.let {
                            viewModel.onAction(BookDetailsAction.OnSelectedBookChange(it))
                        }
                    }
                    BookDetailsRoot(
                        viewModel = viewModel,
                        onBackClick = {
                            navController.navigateUp()
                        })
                }
            }
        }
    }
}