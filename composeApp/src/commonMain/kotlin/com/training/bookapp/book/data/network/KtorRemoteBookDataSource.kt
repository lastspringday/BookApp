package com.training.bookapp.book.data.network

import com.training.bookapp.book.data.dto.BookWorkDto
import com.training.bookapp.book.data.dto.SearchBookResponseDto
import com.training.bookapp.core.data.safeCall
import com.training.bookapp.core.domain.DataError
import com.training.bookapp.core.domain.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class KtorRemoteBookDataSource (
    private val httpClient: HttpClient
): RemoteBookDataSource {
    
    override suspend fun searchBooks(
        query: String,
        resultLimit: Int?
    ): Result<SearchBookResponseDto, DataError.Remote> {
        return safeCall<SearchBookResponseDto> {
            httpClient.get(OpenLibraryApi.SEARCH) {
                parameter("q", query)
                parameter("limit", resultLimit)
                parameter("language", "eng")
                parameter("fields", OpenLibraryApi.SEARCH_FIELDS)
            }
        }
    }
    
    override suspend fun getBookDetails(id: String): Result<BookWorkDto, DataError.Remote> {
        return safeCall<BookWorkDto> {
            httpClient.get(OpenLibraryApi.getDescription(id))
        }
    }
}