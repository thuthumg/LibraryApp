package org.ttm.libraryapp.feature.library.mvi.state

import org.ttm.libraryapp.feature.library.data.vos.ShelfVO


data class ShelvesState(
    val shelves: List<ShelfVO> = listOf()
)
