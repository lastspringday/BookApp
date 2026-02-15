package com.training.bookapp
import android.app.Application
import org.koin.android.ext.koin.androidContext
import com.training.bookapp.di.initKoin

class BookApplication: Application()  {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@BookApplication)
        }
    }
}