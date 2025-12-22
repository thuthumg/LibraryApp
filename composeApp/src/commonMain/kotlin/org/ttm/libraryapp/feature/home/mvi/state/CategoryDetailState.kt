package org.ttm.libraryapp.feature.home.mvi.state

import org.ttm.libraryapp.common.ui.view_mode.ViewMode
import org.ttm.libraryapp.feature.home.data.vos.BookVO

data class CategoryDetailState(
    val bookListVO: List<BookVO> = listOf(),
    val loading : Boolean = false,
    val errorDialogShowStatus: Boolean = false,
    val message: String = "",

    val selectedViewMode: ViewMode = ViewMode.List,
)
