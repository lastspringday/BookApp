package com.training.bookapp.book.data.repo

import com.training.bookapp.book.data.mappers.toBook
import com.training.bookapp.book.data.network.RemoteBookDataSource
import com.training.bookapp.book.domain.Book
import com.training.bookapp.book.domain.BookRepository
import com.training.bookapp.core.domain.DataError
import com.training.bookapp.core.domain.Result
import com.training.bookapp.core.domain.map

class DefaultBookRepository(private val remoteDataSource: RemoteBookDataSource): BookRepository {
    override suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote> {
        return remoteDataSource.searchBooks(query).map { dto ->
            dto.results.map { it.toBook() }
        }
    }
    
    override suspend fun getBookDetails(id: String): Result<String, DataError.Remote> {
        return remoteDataSource.getBookDetails(id).map { dto ->
            dto.description ?: ""
        }
    }
}