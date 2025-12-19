package org.ttm.libraryapp.feature.home.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ListResults(
    @SerialName("list_name")
    val listName: String,

    @SerialName("list_name_encoded")
    val listNameEncoded: String,

    @SerialName("display_name")
    val displayName: String,

    @SerialName("bestsellers_date")
    val bestsellersDate: String,

    @SerialName("previous_published_date")
    val previousPublishedDate: String,

    @SerialName("published_date")
    val publishedDate: String,

    @SerialName("next_published_date")
    val nextPublishedDate: String,

    @SerialName("normal_list_ends_at")
    val normalListEndsAt: Int,

    val updated: String,

    val books: List<BookVO>,

    val corrections: List<String>
)
