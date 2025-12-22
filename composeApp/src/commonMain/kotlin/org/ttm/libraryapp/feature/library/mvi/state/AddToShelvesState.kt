package org.ttm.libraryapp.feature.library.mvi.state

import org.ttm.libraryapp.feature.library.data.vos.ShelfVO

data class AddToShelvesState (
    val shelves: List<ShelfVO> = listOf(),
)