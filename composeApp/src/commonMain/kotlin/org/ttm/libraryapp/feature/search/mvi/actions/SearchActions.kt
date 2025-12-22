package org.ttm.libraryapp.feature.search.mvi.actions

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class SearchActions {

    class TapBack(): SearchActions()
    data class OnSearchTextChanged(val txt: String) : SearchActions()
    class TapSearch(): SearchActions()
    data class TapBookItem(val bookVO: BookVO, val categoryId: Int, val categoryName: String,
    val releasedDate: String) : SearchActions()
    class OnErrorDialogDismissed() : SearchActions()
}