package org.ttm.libraryapp.feature.home.state

import org.ttm.libraryapp.feature.home.data.vos.BookListVO
import org.ttm.libraryapp.feature.home.data.vos.BookVO

data class HomeState(
    val bookListVO: List<BookListVO> = listOf(),
    val readBookList: List<BookVO> = listOf(),
    val loading : Boolean = false,
    val errorDialogShowStatus: Boolean = false,
    val message: String = "",
    val releasedDate: String = ""
)
