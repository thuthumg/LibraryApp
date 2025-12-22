package org.ttm.libraryapp.feature.library.mvi.actions

import org.ttm.libraryapp.common.ui.view_mode.ViewMode
import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class BooksActions {
    data class SelectFilter(val filter: BookFilterChip) : BooksActions()
    data class SelectViewMode(val viewMode: ViewMode) : BooksActions()
    data class TapAddToShelves(val bookVO: BookVO) : BooksActions()

    data class TapLongPress(val bookVO: BookVO): BooksActions()

    class OnDialogDismissed: BooksActions()
}