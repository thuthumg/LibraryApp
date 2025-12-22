package org.ttm.libraryapp.feature.main.mvi.events

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class MainEvents {

    data class NavigateToCategoryDetail(val categoryName: String): MainEvents()
    data class NavigateToBookDetail(val bookVO: BookVO): MainEvents()
    class NavigateToSearch: MainEvents()
    class NavigateToShelfCreate: MainEvents()
    data class NavigateToAddToShelves(val bookVO: BookVO):  MainEvents()
    data class NavigateToShelfDetail(val detailId: Int): MainEvents()


}