package org.ttm.libraryapp.feature.search.data.vos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@Serializable
data class GoogleBookVO(
    @SerialName("id")
    var id:String?,
    @SerialName("volumeInfo")
    var volumeInfo:VolumeInfoVO?
){
    fun convertToBookVO(position: Int): BookVO {


        return BookVO(
            id = position,
            categoryId = position,
            categoryName = volumeInfo?.categories?.joinToString(","),
            author = volumeInfo?.authors?.joinToString(","),
            bookImage = "${volumeInfo?.imageLinks?.thumbnail}".replace("http://","https://"),
            // bookImageWidth = 60,
            // bookImageHeight = 80,
            // boookReviewLink = "",
            contributor = "",
            contributorNote = "",
            // createdDate = volumeInfo?.publishedDate+" 00:00:00",
            description = volumeInfo?.description,
            // price = "0.0",
            // bookUri = "",
            publisher = volumeInfo?.publisher,
            title = volumeInfo?.title,
            releasedDate = null,
            rank = null,
            rankLastWeek = null,
            weeksOnList = null,
            asterisk = null,
            dagger = null,
            primaryIsbn13 = null,
            amazonProductUrl = null,
            ageGroup = null,
            bookReviewLink = null,
            sundayReviewLink =null,
            //  updatedDate = volumeInfo?.publishedDate +" 00:00:00"
        )



    }
}


