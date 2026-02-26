package com.training.bookapp.book.data.repo

import androidx.sqlite.SQLiteException
import com.training.bookapp.book.data.database.FavoriteBookDao
import com.training.bookapp.book.data.mappers.toBook
import com.training.bookapp.book.data.mappers.toBookEntity
import com.training.bookapp.book.data.network.RemoteBookDataSource
import com.training.bookapp.book.domain.Book
import com.training.bookapp.book.domain.BookRepository
import com.training.bookapp.core.domain.DataError
import com.training.bookapp.core.domain.EmptyResult
import com.training.bookapp.core.domain.Result
import com.training.bookapp.core.domain.map
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultBookRepository(
    private val remoteDataSource: RemoteBookDataSource,
    private val favoriteBookDao: FavoriteBookDao
): BookRepository {
    override suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote> {
        return remoteDataSource.searchBooks(query).map { dto ->
            dto.results.map { it.toBook() }
        }
    }
    
    override suspend fun getBookDetails(id: String): Result<String, DataError> {
        val localBook = favoriteBookDao.getFavoriteBook(id)
        return if (localBook != null) {
            Result.Success(localBook.description ?: "")
        } else {
            remoteDataSource.getBookDetails(id).map { dto ->
                dto.description ?: ""
            }
        }
    }
    
    override fun getFavoriteBooks(): Flow<List<Book>> {
        return favoriteBookDao.getFavorites().map { entities ->
            entities.map { it.toBook() }
        }
    }
    
    override fun isBookFavorite(id: String): Flow<Boolean> {
        return favoriteBookDao.getFavorites().map { entities ->
            entities.any { it.id == id }
        }
    }
    
    override suspend fun markAsFavorite(book: Book): EmptyResult<DataError.Local> {
        return try {
            favoriteBookDao.upsert(book.toBookEntity())
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }
    
    override suspend fun unmarkAsFavorite(id: String) {
        favoriteBookDao.deleteFavoriteBook(id)
    }
}