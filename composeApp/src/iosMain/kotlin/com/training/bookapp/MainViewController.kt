package com.training.bookapp

import androidx.compose.ui.window.ComposeUIViewController
import com.training.bookapp.app.App
import com.training.bookapp.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}