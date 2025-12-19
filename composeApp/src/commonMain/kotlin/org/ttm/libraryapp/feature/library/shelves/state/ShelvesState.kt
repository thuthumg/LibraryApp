package org.ttm.libraryapp.feature.library.shelves.state

import org.ttm.libraryapp.feature.library.shelves.data.vos.ShelfVO

data class ShelvesState(
    val shelves: List<ShelfVO> = listOf()
)
