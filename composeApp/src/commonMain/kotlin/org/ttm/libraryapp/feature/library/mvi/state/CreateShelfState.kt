package org.ttm.libraryapp.feature.library.mvi.state

import org.ttm.libraryapp.feature.library.data.vos.ShelfVO


data class CreateShelfState(
    val shelfName: String = "",
    val shelfVO: ShelfVO? = null,
    val message: String = ""
)
