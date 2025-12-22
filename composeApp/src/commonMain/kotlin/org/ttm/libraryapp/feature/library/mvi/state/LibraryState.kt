package org.ttm.libraryapp.feature.library.mvi.state

import org.ttm.libraryapp.common.ui.BookFilterChip


data class LibraryState(
    val selectedFilter: BookFilterChip = BookFilterChip.TITLE_AZ,
    val selectedTab: Int = 0,
    val onDialogOpened : Boolean = false
)