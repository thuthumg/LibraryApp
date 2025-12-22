package org.ttm.libraryapp.feature.home.mvi.events

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class HomeEvents {

    data class NavigateToBookDetail(val bookVO: BookVO): HomeEvents()
    data class NavigateToCategoryDetail(val categoryName: String): HomeEvents()
    class NavigateToSearch: HomeEvents()
}