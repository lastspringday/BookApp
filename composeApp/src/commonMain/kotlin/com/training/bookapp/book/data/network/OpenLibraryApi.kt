package com.training.bookapp.book.data.network

object OpenLibraryApi {
    private const val BASE_URL = "https://openlibrary.org/"
    const val SEARCH = "$BASE_URL/search.json"
    private const val WORKS = "$BASE_URL/works"
    
    fun getDescription(bookId: String) = "$WORKS/$bookId.json"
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