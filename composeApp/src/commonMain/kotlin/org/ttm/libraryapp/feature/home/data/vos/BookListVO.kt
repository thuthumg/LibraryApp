package org.ttm.libraryapp.feature.home.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookListVO(
    @SerialName("list_id")
    val listId: Int,

    @SerialName("list_name")
    val listName: String,

    @SerialName("list_name_encoded")
    val listNameEncoded: String,

    @SerialName("display_name")
    val displayName: String,

    val updated: String,

    val books: List<BookVO>
)
