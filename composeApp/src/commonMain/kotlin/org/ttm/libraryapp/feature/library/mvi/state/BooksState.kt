package org.ttm.libraryapp.feature.library.mvi.state

import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.common.ui.view_mode.ViewMode
import org.ttm.libraryapp.feature.home.data.vos.BookVO

data class BooksState(
    val readBookList: List<BookVO> = listOf(),
    val selectedFilter: BookFilterChip = BookFilterChip.TITLE_AZ,
    val selectedViewMode: ViewMode = ViewMode.List,
    val showMoreBottomSheet: Boolean = false,
    val selectedBookItem: BookVO? = null
)
