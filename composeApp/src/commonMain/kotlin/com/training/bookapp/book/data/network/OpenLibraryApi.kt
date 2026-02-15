package com.training.bookapp.book.data.network

object OpenLibraryApi {
    private const val BASE_URL = "https://openlibrary.org/"
    const val SEARCH = "$BASE_URL/search.json"
    
    val SEARCH_FIELDS = listOf(
        "key",
        "title",
        "author_name",
        "author_key",
        "cover_edition_key",
        "cover_i",
        "ratings_average",
        "ratings_count",
        "first_publish_year",
        "language",
        "number_of_pages_median",
        "edition_count"
    ).joinToString(",")
}