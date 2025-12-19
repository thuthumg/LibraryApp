package org.ttm.libraryapp.feature.library.books.state

import org.ttm.libraryapp.feature.home.data.vos.BookVO

data class BooksState(
    val readBookList: List<BookVO> = listOf(),
    val titleFilterState: Boolean = false ,
    val genreFilterState: Boolean = false ,
    val authorFilterState: Boolean = false ,
)
