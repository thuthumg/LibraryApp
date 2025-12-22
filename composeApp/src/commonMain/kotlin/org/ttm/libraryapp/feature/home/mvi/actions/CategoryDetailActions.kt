package org.ttm.libraryapp.feature.home.mvi.actions

import org.ttm.libraryapp.common.ui.view_mode.ViewMode
import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class CategoryDetailActions {

    data class SelectViewMode(val viewMode: ViewMode) : CategoryDetailActions()

    data class TapBookItem(val bookVO: BookVO): CategoryDetailActions()

    class TapSearch() : CategoryDetailActions()

}