package org.ttm.libraryapp.feature.library.mvi.events

sealed class CreateShelfEvents {
    class NavigateToShelves() : CreateShelfEvents()
}