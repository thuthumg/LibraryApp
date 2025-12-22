package org.ttm.libraryapp.feature.library.mvi.actions

import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.feature.home.data.vos.BookVO


sealed class LibraryActions {

    class TapSearch: LibraryActions()
    data class TapTitleTab(val selectedTab: Int): LibraryActions()
    data class TapFilter(val filter: BookFilterChip) : LibraryActions()
    class OnDialogOpened() : LibraryActions()
    class TapCreateNew(): LibraryActions()
    data class TapAddToShelves(val bookVO: BookVO): LibraryActions()
    data class TapShelfDetail(val shelfId: Int): LibraryActions()

}