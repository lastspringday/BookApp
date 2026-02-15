package com.training.bookapp.book.presentation.book_list.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.training.bookapp.book.domain.Book

@Composable
fun BookList(
    modifier: Modifier = Modifier,
    books: List<Book>,
    scrollState: LazyListState = rememberLazyListState(),
    onBookClick: (Book) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        state = scrollState,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(all = 16.dp)
    ) {
        items(books, key = {
            it.id
        }) { book ->
            BookListItem(
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxWidth(),
                book = book,
                onClick = { onBookClick(book) })
        }
    }
}

@Composable
@Preview
fun BookListPreview() {
     val books = (1..100).map {
        Book(
            id = it.toString(),
            title = "Book $it",
            imageUrl = "https://test.com",
            authors = listOf("Philipp Lackner"),
            description = "Description $it",
            languages = emptyList(),
            averageRating = 4.67854,
            ratingsCount = 5,
            numPages = 100,
            numEditions = 3,
            firstPublishedYear = "2021"
        )
    }
    BookList(
        books = books,
        onBookClick = {}
    )
}