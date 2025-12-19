package org.ttm.libraryapp.core.persistence

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.room.TypeConverters
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.persistence.daos.BookDao
import org.ttm.libraryapp.feature.library.shelves.data.vos.ShelfVO
import org.ttm.libraryapp.feature.library.shelves.persistence.daos.ShelfDao
import org.ttm.libraryapp.feature.library.shelves.persistence.type_converter.BookListTypeConverter

@Database(
    entities = [
        BookVO::class,
        ShelfVO::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(
    BookListTypeConverter::class
)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase(){
    abstract fun bookDao(): BookDao

    abstract fun shelfDao(): ShelfDao
}

@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor: RoomDatabaseConstructor<AppDatabase>{
    override fun initialize(): AppDatabase
}