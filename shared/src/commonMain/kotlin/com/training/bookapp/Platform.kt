package com.training.bookapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform