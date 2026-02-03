package com.training.bookapp.book.domain

import org.jetbrains.compose.resources.DrawableResource

data class Book(
    val id: String,
    val title: String,
    val authors: List<String>,
    val imageUrl: String,
    val languages: List<String>,
    val description: String?,
    val firstPublishedYear: String?,
    val averageRaiting: Double?,
    val ratingsCount: Int?,
    val numPages: Int?,
    val numEditions: Int?
)
