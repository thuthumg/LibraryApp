package org.ttm.libraryapp.feature.home.mvi.state

data class BookDetailState(
    val bookTitle: String = "",
    val authorName: String = "",
    val bookImage: String = "",
    val desc: String = ""
)
