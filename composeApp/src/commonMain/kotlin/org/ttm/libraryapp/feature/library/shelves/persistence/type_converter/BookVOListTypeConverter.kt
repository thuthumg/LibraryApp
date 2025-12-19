package org.ttm.libraryapp.feature.library.shelves.persistence.type_converter

import androidx.room.TypeConverter
import org.ttm.libraryapp.core.utils.universalJsonParser
import org.ttm.libraryapp.feature.home.data.vos.BookVO


class BookListTypeConverter {

    @TypeConverter
    fun fromBookList(bookVOList: List<BookVO>?): String{
        return bookVOList.let {
            universalJsonParser.encodeToString(it)
        }
    }

    @TypeConverter
    fun toBookList(jsonString: String): List<BookVO>?{
        return jsonString.let {
            universalJsonParser.decodeFromString(it)
        }
    }
}