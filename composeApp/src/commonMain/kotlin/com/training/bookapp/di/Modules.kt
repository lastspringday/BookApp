package com.training.bookapp.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.training.bookapp.book.data.database.BookDatabase
import com.training.bookapp.book.data.database.DatabaseFactory
import com.training.bookapp.book.data.network.KtorRemoteBookDataSource
import com.training.bookapp.book.data.network.RemoteBookDataSource
import com.training.bookapp.book.data.repo.DefaultBookRepository
import com.training.bookapp.book.domain.BookRepository
import com.training.bookapp.book.presentation.SelectedViewModel
import com.training.bookapp.book.presentation.book_details.BookDetailsViewModel
import com.training.bookapp.book.presentation.book_list.BookListViewModel
import com.training.bookapp.core.data.HttpClientFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
    singleOf(::DefaultBookRepository).bind<BookRepository>()
    single {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }
    single {
        get<BookDatabase>().dao }
    viewModelOf(::BookListViewModel)
    viewModelOf(::SelectedViewModel)
    viewModelOf(::BookDetailsViewModel)
}