package org.ttm.libraryapp.feature.home.state

import org.ttm.libraryapp.feature.home.data.vos.BookVO

data class CategoryDetailState(
    val bookListVO: List<BookVO> = listOf(),
    val loading : Boolean = false,
    val errorDialogShowStatus: Boolean = false,
    val message: String = ""
)
