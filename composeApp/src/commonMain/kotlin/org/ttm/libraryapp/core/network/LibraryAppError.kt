package org.ttm.libraryapp.core.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LibraryAppError(
    var errorType: LibraryAppErrorEnums? = null,
    @SerialName("error")
    val error: String
)