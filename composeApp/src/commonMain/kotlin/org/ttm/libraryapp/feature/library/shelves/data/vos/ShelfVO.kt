package org.ttm.libraryapp.feature.library.shelves.data.vos

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@Entity(tableName = "shelves")
@Serializable
data class ShelfVO(

    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    @ColumnInfo(name = "shelf_name")
    var shelfName: String?,

    @ColumnInfo(name = "books_list")
    var booksList: List<BookVO>?,

    @ColumnInfo(name = "isSelected")
    var isSelected:Boolean = false

)