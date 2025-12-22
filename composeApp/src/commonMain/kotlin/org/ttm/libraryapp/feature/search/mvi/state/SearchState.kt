package org.ttm.libraryapp.feature.search.mvi.state

import org.ttm.libraryapp.feature.home.data.vos.BookVO

data class SearchState(
    val searchTxt: String = "",
    val bookListVO: List<BookVO> = listOf(),
    val loading : Boolean = false,
    val message: String = "",
)
