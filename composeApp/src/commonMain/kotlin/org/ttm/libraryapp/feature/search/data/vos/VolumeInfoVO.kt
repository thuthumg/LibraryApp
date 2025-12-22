package org.ttm.libraryapp.feature.search.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VolumeInfoVO(

    @SerialName("title")
    var title: String?,
    @SerialName("subtitle")
    var subtitle: String?,
    @SerialName("authors")
    var authors: List<String>?,
    @SerialName("publisher")
    var publisher: String?,
    @SerialName("publishedDate")
    var publishedDate: String?,
    @SerialName("description")
    var description: String?,
    @SerialName("categories")
    var categories: List<String>?,
    @SerialName("imageLinks")
    var imageLinks: ImageLinksVO?

)
