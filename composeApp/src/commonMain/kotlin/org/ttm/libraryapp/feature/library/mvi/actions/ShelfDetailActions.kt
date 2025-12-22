package org.ttm.libraryapp.feature.library.mvi.actions

import org.ttm.libraryapp.common.ui.BookFilterChip
import org.ttm.libraryapp.common.ui.view_mode.ViewMode
import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class ShelfDetailActions {

    class TapBack(): ShelfDetailActions()

    class TapNewShelfEdited() : ShelfDetailActions()

     class TapRenameShelf(): ShelfDetailActions()

     class TapDeleteShelf(): ShelfDetailActions()

    class TapViewMode(val viewMode: ViewMode): ShelfDetailActions()

    data class OnDeleteDialogDismissed(val shelfId: Int): ShelfDetailActions()

   // class TapConfirm() : ShelfDetailActions()

    class TapCancel(): ShelfDetailActions()

    class TapDone(): ShelfDetailActions()

    class OnTextChanged( val txt : String): ShelfDetailActions()

    //Filter

    data class SelectFilter(val filter: BookFilterChip) : ShelfDetailActions()
    data class SelectViewMode(val viewMode: ViewMode) : ShelfDetailActions()
    data class TapAddToShelves(val bookVO: BookVO) : ShelfDetailActions()

    data class TapLongPress(val bookVO: BookVO): ShelfDetailActions()

    class OnDialogDismissed: ShelfDetailActions()
}