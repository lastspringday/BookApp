package com.training.bookapp.book.presentation

import androidx.lifecycle.ViewModel
import com.training.bookapp.book.domain.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SelectedViewModel: ViewModel() {
    private val _selectedBook = MutableStateFlow<Book?>(null)
    val selectedBook = _selectedBook.asStateFlow()
    
    fun onBookSelected(book: Book?) {
        _selectedBook.value = book
    }
}