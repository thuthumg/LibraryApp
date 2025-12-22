package org.ttm.libraryapp.feature.library.mvi.state

import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.common.ui.view_mode.ViewMode
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.library.data.vos.ShelfVO

data class ShelfDetailState(
    val showDeleteMsg: Boolean = false,
    val shelfBookList: List<BookVO> = listOf(),
    val shelfVO: ShelfVO? = null,
    val showShelfEditAlertDialog: Boolean = false,
    val selectedViewMode: ViewMode = ViewMode.List,
    val isRenameShelf : Boolean = false,
    val emptyStatus: Boolean = false,
   // val txt: String = "",

    val selectedFilter: BookFilterChip = BookFilterChip.TITLE_AZ,
    val showMoreBottomSheet: Boolean = false,
    val selectedBookItem: BookVO? = null
)
