package com.training.bookapp.book.data.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [BookEntity::class],
    version = 1
)
@TypeConverters(
    StringListTypeConverter::class
)
@ConstructedBy(BookDatabaseConstructor::class)
abstract class BookDatabase: RoomDatabase() {
    abstract val dao: FavoriteBookDao
    
    companion object {
        const val DB_NAME = "book.db"
    }
}