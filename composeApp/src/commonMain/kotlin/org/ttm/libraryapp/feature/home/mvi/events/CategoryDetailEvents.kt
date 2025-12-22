package org.ttm.libraryapp.feature.home.mvi.events

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class CategoryDetailEvents {

    data class NavigateToBookDetail(val bookVO: BookVO): CategoryDetailEvents()
    class NavigateToSearch(): CategoryDetailEvents()
}