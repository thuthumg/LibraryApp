package org.ttm.libraryapp.feature.home.mvi.events

sealed class BookDetailEvents {

    class NavigateToBack: BookDetailEvents()
}