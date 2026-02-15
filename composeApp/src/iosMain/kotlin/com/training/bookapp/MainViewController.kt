package com.training.bookapp

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.training.bookapp.app.App
import io.ktor.client.engine.darwin.Darwin

fun MainViewController() = ComposeUIViewController { App(
    engine = remember { Darwin.create() }) }