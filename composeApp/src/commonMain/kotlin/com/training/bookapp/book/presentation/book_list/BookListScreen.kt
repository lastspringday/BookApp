package com.training.bookapp.book.presentation.book_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.TabRowDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.favorites
import bookapp.composeapp.generated.resources.no_favorite_books
import bookapp.composeapp.generated.resources.no_search_results
import bookapp.composeapp.generated.resources.search_results
import com.training.bookapp.book.domain.Book
import com.training.bookapp.book.presentation.book_list.components.BookListScreenTab
import com.training.bookapp.book.presentation.book_list.components.BookListTab
import com.training.bookapp.book.presentation.book_list.components.BookSearchBar
import com.training.bookapp.design_system.BookAppTheme
import com.training.bookapp.design_system.DesertWhite
import com.training.bookapp.design_system.SandYellow
import org.jetbrains.compose.resources.stringResource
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
    val pagerState = rememberPagerState {2}
    
    val searchResultsListState = rememberLazyListState()
    val favouritesListState = rememberLazyListState()
    
    LaunchedEffect(state.searchResult) {
        searchResultsListState.animateScrollToItem(0)
    }
    
    LaunchedEffect(state.selectedTabIndex) {
        pagerState.animateScrollToPage(state.selectedTabIndex)
    }
    
    LaunchedEffect(pagerState.currentPage) {
        onAction(BookListAction.OnTabSelected(pagerState.currentPage))
    }
    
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
        Surface(color = DesertWhite,
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SecondaryTabRow(
                    selectedTabIndex = state.selectedTabIndex,
                    modifier = Modifier
                        .padding(vertical = 12.dp)
                        .widthIn(max = 700.dp)
                        .fillMaxWidth(),
                    containerColor = DesertWhite,
                    indicator = {
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(
                                selectedTabIndex = state.selectedTabIndex
                            ),
                            color = SandYellow
                        )
                    }
                ) {
                    BookListScreenTab(
                        isSelected = state.selectedTabIndex == 0,
                        title = stringResource(Res.string.search_results),
                        onTabClick = {
                            onAction(BookListAction.OnTabSelected(0))
                        })
                    BookListScreenTab(
                        isSelected = state.selectedTabIndex == 1,
                        title = stringResource(Res.string.favorites),
                        onTabClick = {
                            onAction(BookListAction.OnTabSelected(1))
                        })
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) { pageIndex ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        when (pageIndex) {
                            0 -> {
                                BookListTab(
                                    isLoading = state.isLoading,
                                    errorMessage = state.error?.asString(),
                                    emptyListMessage = stringResource(Res.string.no_search_results),
                                    books = state.searchResult,
                                    booksListState = searchResultsListState,
                                    onBookClick = {
                                        onAction(BookListAction.OnBookClick(it))
                                    }
                                )
                            }
                            
                            1 -> {
                                BookListTab(
                                    errorMessage = state.error?.asString(),
                                    emptyListMessage = stringResource(Res.string.no_favorite_books),
                                    books = state.favouritesList,
                                    booksListState = favouritesListState,
                                    onBookClick = {
                                        onAction(BookListAction.OnBookClick(it))
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

}

@Preview
@Composable
private fun BookListScreenPreview() {
    val books = (1..100).map {
        Book(
            id = it.toString(),
            title = "Harry Potter $it",
            authors = listOf("J.K. Rowling"),
            imageUrl = "",//"https://edit.org/images/cat/book-covers-big-2019101610.jpg",
            languages = listOf("English"),
            description = "Harry Potter is a series of seven fantasy novels written by British author J. K. Rowling.",
            firstPublishedYear = "1997",
            averageRating = 4.5,
            ratingsCount = 1000,
            numPages = 300,
            numEditions = 10,
        )
    }
    BookAppTheme {
        BookListScreen(
            state = BookListState(searchResult = books,
                favouritesList = emptyList()),
            onAction = {}
        )
    }
}