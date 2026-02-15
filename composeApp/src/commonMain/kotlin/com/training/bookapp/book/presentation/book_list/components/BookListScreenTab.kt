package com.training.bookapp.book.presentation.book_list.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.training.bookapp.book.presentation.book_list.BookListAction
import com.training.bookapp.design_system.SandYellow

@Composable
fun BookListScreenTab(
    modifier: Modifier = Modifier,
    isSelected: Boolean,
    title: String,
    onTabClick: () -> Unit,
) {
    Tab(
        selected = isSelected,
        onClick = onTabClick,
        modifier = modifier,
        selectedContentColor = SandYellow,
        unselectedContentColor = Color.Black.copy(alpha = 0.5f)
    ) {
        Text(
            text = title,
            modifier = Modifier
                .padding(vertical = 12.dp)
        )
    }
}

@Composable
@Preview
fun BookListScreenTabPreview() {
    BookListScreenTab(
        isSelected = false,
        title = "Books",
        onTabClick = {}
    )
}