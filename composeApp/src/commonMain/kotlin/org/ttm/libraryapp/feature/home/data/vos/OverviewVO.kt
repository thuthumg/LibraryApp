package org.ttm.libraryapp.feature.home.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OverviewVO(
    @SerialName("bestsellers_date")
    val bestsellersDate: String,

    @SerialName("previous_published_date")
    val previousPublishedDate: String,

    @SerialName("published_date")
    val publishedDate: String,

    @SerialName("next_published_date")
    val nextPublishedDate: String,

    @SerialName("lists")
    val lists: List<BookListVO>
)
