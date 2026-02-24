package com.training.bookapp.book.presentation.book_details

import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import bookapp.composeapp.generated.resources.Res
import bookapp.composeapp.generated.resources.description_unavailable
import bookapp.composeapp.generated.resources.go_back
import bookapp.composeapp.generated.resources.languages
import bookapp.composeapp.generated.resources.pages
import bookapp.composeapp.generated.resources.rating
import bookapp.composeapp.generated.resources.synopsis
import com.training.bookapp.book.domain.Book
import com.training.bookapp.book.presentation.book_details.components.BlurredImageBackground
import com.training.bookapp.book.presentation.book_details.components.BookChip
import com.training.bookapp.book.presentation.book_details.components.ChipSize
import com.training.bookapp.book.presentation.book_details.components.TitledContent
import com.training.bookapp.design_system.BookAppTheme
import com.training.bookapp.design_system.SandYellow
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.round

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailsRoot(
    viewModel: BookDetailsViewModel,
    onBackClick: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    BookDetailsScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is BookDetailsAction.OnBackClick -> onBackClick()
                else -> Unit
            }
            viewModel.onAction(action = action)
        }
    )
}

@Composable
fun BookDetailsScreen(
    state: BookDetailsState,
    onAction: (BookDetailsAction) -> Unit,
) {
    println("BookDetailsScreen")
    Box {
        BlurredImageBackground(
            imageUrl = state.book?.imageUrl,
            isFavorite = state.isFavorite,
            onFavoriteClick = {
                onAction(BookDetailsAction.OnFavoriteClick)
            },
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier.widthIn(700.dp).verticalScroll(
                    rememberScrollState(),
                ).padding(horizontal = 16.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                state.book?.let { book ->
                    Text(
                        text = state.book.title,
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = state.book.authors.joinToString(),
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                    Row(
                        modifier = Modifier
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        book.averageRating?.let { rating ->
                            TitledContent(
                                title = stringResource(Res.string.rating),
                            ) {
                                BookChip {
                                    Text(
                                        text = "${round(rating * 10) / 10.0}"
                                    )
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = SandYellow
                                    )
                                }
                            }
                        }
                        book.numPages?.let { pageCount ->
                            TitledContent(
                                title = stringResource(Res.string.pages),
                            ) {
                                BookChip {
                                    Text(text = pageCount.toString())
                                }
                            }
                        }
                    }
                    
                    if (state.book.languages.isNotEmpty()) {
                        TitledContent(
                            title = stringResource(Res.string.languages),
                            modifier = Modifier
                                .padding(vertical = 8.dp)
                        ) {
                            FlowRow(
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.wrapContentSize(Alignment.Center)
                            ) {
                                state.book.languages.forEach { language ->
                                    BookChip(
                                        size = ChipSize.SMALL,
                                        modifier = Modifier.padding(2.dp)
                                    ) {
                                        Text(
                                            text = language.uppercase(),
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }
                            }
                        }
                    }
                    
                    Text(
                        text = stringResource(Res.string.synopsis),
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .align(Alignment.Start)
                            .fillMaxWidth()
                            .padding(
                                top = 24.dp,
                                bottom = 8.dp
                            )
                    )
                    if (state.isLoading) {
                        CircularProgressIndicator()
                    } else {
                        Text(
                            text = if (state.book.description.isNullOrBlank()) {
                                stringResource(Res.string.description_unavailable)
                            } else {
                                state.book.description
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Justify,
                            color = if (state.book.description.isNullOrBlank()) {
                                Color.Black.copy(alpha = 0.4f)
                            } else Color.Black,
                            modifier = Modifier
                                .padding(vertical = 8.dp)
                        )
                    }
                }
            }
        }
        
        IconButton(
            onClick = {
                onAction(BookDetailsAction.OnBackClick)
            },
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 16.dp, start = 16.dp)
                .statusBarsPadding()
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(Res.string.go_back),
                tint = Color.Black
            )
        }
        
    }
    
}

@Preview
@Composable
private fun Preview() {
    BookAppTheme {
        BookDetailsScreen(
            state = BookDetailsState(
                book = Book(
                    title = "Harry Potter",
                    authors = listOf("J.K. Rowling"),
                    imageUrl = "https://brightspotcdn.byu.edu/dims4/default/4552982/2147483647/strip/true/crop/677x1024+0+0/resize/677x1024!/quality/90/?url=https%3A%2F%2Fbrigham-young-brightspot-us-east-2.s3.us-east-2.amazonaws.com%2Fb1%2F20%2Fc9ade8ab07b09a861bbfdea7f60e%2Fhp71-677x1024.jpg",
                    languages = listOf("English"),
                    description = "Harry Potter is a series of seven fantasy novels written by British author J. K. Rowling.",
                    firstPublishedYear = "1997",
                    averageRating = 4.5,
                    ratingsCount = 1000,
                    numPages = 300,
                    numEditions = 10,
                    id = "1"
                ),
            ),
            onAction = {}
        )
    }
}