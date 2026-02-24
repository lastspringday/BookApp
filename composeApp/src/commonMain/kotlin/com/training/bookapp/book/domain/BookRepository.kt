package com.training.bookapp.book.domain

import com.training.bookapp.core.domain.DataError
import com.training.bookapp.core.domain.Result

interface BookRepository {
    suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote>
    suspend fun getBookDetails(id: String): Result<String, DataError.Remote>
}