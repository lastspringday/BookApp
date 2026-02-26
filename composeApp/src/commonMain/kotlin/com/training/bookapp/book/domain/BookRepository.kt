package com.training.bookapp.book.domain

import com.training.bookapp.core.domain.DataError
import com.training.bookapp.core.domain.EmptyResult
import com.training.bookapp.core.domain.Result
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote>
    suspend fun getBookDetails(id: String): Result<String, DataError>
    fun getFavoriteBooks(): Flow<List<Book>>
    fun isBookFavorite(id: String): Flow<Boolean>
    suspend fun markAsFavorite(book: Book): EmptyResult<DataError.Local>
    suspend fun unmarkAsFavorite(id: String)
}