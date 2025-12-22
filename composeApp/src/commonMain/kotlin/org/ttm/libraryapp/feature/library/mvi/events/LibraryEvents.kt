package org.ttm.libraryapp.feature.library.mvi.events

import org.ttm.libraryapp.feature.home.data.vos.BookVO


sealed class LibraryEvents {

    class NavigateToSearch: LibraryEvents()
    class NavigateToShelfCreate(): LibraryEvents()
    data class NavigateToAddToShelves(val bookVO: BookVO): LibraryEvents()
    data class NavigateToShelfDetail(val shelfId: Int): LibraryEvents()

}