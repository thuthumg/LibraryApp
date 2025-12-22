package org.ttm.libraryapp.feature.library.mvi.events

import org.ttm.libraryapp.feature.home.data.vos.BookVO

sealed class BooksEvents{
    class NavigateToAddToShelves(val bookVO: BookVO): BooksEvents()
}