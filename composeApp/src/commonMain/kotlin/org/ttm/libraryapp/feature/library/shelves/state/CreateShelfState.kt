package org.ttm.libraryapp.feature.library.shelves.state

import org.ttm.libraryapp.feature.library.shelves.data.vos.ShelfVO

data class CreateShelfState(
    val shelfName: String = "",
    val shelfVO: ShelfVO? = null,
    val message: String = ""
)
