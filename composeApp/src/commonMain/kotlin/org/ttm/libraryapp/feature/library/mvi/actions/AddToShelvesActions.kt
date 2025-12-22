package org.ttm.libraryapp.feature.library.mvi.actions

import org.ttm.libraryapp.feature.library.data.vos.ShelfVO

sealed class AddToShelvesActions{
    class TapClose(): AddToShelvesActions()
    class TapDone(): AddToShelvesActions()
    data class TapShelfItemCheckbox(val shelfVO: ShelfVO) : AddToShelvesActions()
}