package org.ttm.libraryapp.feature.home.data.vos

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Entity("books")
@Serializable
data class BookVO(

    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    @ColumnInfo(name = "category_id")
    var categoryId: Int?,

    @ColumnInfo(name = "category_name")
    var categoryName: String?,

    @ColumnInfo(name = "published_date")
    val releasedDate: String?,

    @ColumnInfo(name ="rank")
    @SerialName("rank")
    val rank: Int?,

    @ColumnInfo(name ="rank_last_week")
    @SerialName("rank_last_week")
    val rankLastWeek: Int?,


    @ColumnInfo(name ="weeks_on_list")
    @SerialName("weeks_on_list")
    val weeksOnList: Int?,


    @ColumnInfo(name ="asterisk")
    @SerialName("asterisk")
    val asterisk: Int?,


    @ColumnInfo(name ="dagger")
    @SerialName("dagger")
    val dagger: Int?,


    @ColumnInfo(name ="primary_isbn13")
    @SerialName("primary_isbn13")
    val primaryIsbn13: String?,

    @ColumnInfo(name ="publisher")
    @SerialName("publisher")
    val publisher: String?,

    @ColumnInfo(name ="description")
    @SerialName("description")
    val description: String?,

    @ColumnInfo(name ="title")
    @SerialName("title")
    val title: String?,

    @ColumnInfo(name ="author")
    @SerialName("author")
    val author: String?,

    @ColumnInfo(name ="contributor")
    @SerialName("contributor")
    val contributor: String?,

    @ColumnInfo(name ="contributor_note")
    @SerialName("contributor_note")
    val contributorNote: String?,

    @ColumnInfo(name ="book_image")
    @SerialName("book_image")
    val bookImage: String?,

    @ColumnInfo(name ="amazon_product_url")
    @SerialName("amazon_product_url")
    val amazonProductUrl: String?,

    @ColumnInfo(name ="age_group")
    @SerialName("age_group")
    val ageGroup: String?,

    @ColumnInfo(name ="book_review_link")
    @SerialName("book_review_link")
    val bookReviewLink: String?,

    @ColumnInfo(name ="sunday_review_link")
    @SerialName("sunday_review_link")
    val sundayReviewLink: String?
)

