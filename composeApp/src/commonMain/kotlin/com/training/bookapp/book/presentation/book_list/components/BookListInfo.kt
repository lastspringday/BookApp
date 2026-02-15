package com.training.bookapp.book.presentation.book_list.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BookListInfo(info: String, color: Color = Color.Black) {
    Text(
        text = info,
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.headlineSmall,
        color = color,
    )
}

@Composable
@Preview
fun BookListInfoPreview() {
    BookListInfo(info = "No books found")
}