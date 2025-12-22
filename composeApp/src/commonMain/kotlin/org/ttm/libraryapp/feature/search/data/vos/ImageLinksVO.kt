package org.ttm.libraryapp.feature.search.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ImageLinksVO(

    @SerialName("smallThumbnail")
    var smallThumbnail:String?,
    @SerialName("thumbnail")
    var thumbnail:String?

)
