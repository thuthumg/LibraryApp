package org.ttm.libraryapp.feature.home.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NyTimesOverviewVO(
    val status: String,
    val copyright: String,
    @SerialName("num_results")
    val numResults: Int,
    val results: OverviewVO
)
