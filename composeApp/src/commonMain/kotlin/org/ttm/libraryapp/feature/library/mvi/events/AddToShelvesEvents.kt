package org.ttm.libraryapp.feature.library.mvi.events

sealed class AddToShelvesEvents {
    class NavigateToBooks(): AddToShelvesEvents()
    class NavigateToShelves(): AddToShelvesEvents()
}