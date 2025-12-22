package org.ttm.libraryapp.feature.search.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GoogleBooksListResponse(

    @SerialName("items")
    var items: List<GoogleBookVO>?
)
