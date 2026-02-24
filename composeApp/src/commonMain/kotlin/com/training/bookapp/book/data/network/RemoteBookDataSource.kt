package com.training.bookapp.book.data.network

import com.training.bookapp.book.data.dto.BookWorkDto
import com.training.bookapp.book.data.dto.SearchBookResponseDto
import com.training.bookapp.core.domain.DataError
import com.training.bookapp.core.domain.Result

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ): Result<SearchBookResponseDto, DataError.Remote>
    
    suspend fun getBookDetails(
        id: String
    ): Result<BookWorkDto, DataError.Remote>

}