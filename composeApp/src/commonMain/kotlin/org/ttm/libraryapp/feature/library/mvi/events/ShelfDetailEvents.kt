package org.ttm.libraryapp.feature.library.mvi.events

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class ShelfDetailEvents {

    class NavigateToShelves() : ShelfDetailEvents()
    class NavigateToAddToShelves(val bookVO: BookVO) : ShelfDetailEvents()


}