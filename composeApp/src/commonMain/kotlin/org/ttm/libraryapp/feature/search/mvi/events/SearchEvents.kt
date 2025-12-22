package org.ttm.libraryapp.feature.search.mvi.events

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class SearchEvents {
    class NavigateToBack(): SearchEvents()

    data class NavigateToBookDetail(val bookVO: BookVO) : SearchEvents()
}