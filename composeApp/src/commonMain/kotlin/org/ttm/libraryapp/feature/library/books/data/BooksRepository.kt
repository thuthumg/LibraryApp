package org.ttm.libraryapp.feature.library.books.data

import kotlinx.coroutines.flow.Flow
import org.ttm.libraryapp.core.persistence.AppDatabaseProvider
import org.ttm.libraryapp.feature.home.data.vos.BookVO

object BooksRepository {

    val appDatabase = AppDatabaseProvider.appDatabase

    fun getAllBooksFromDb(): Flow<List<BookVO>> {
        return appDatabase.bookDao().getAllBooksFromDb()
    }

    fun getReadBooksSortedByTitleAsc(): Flow<List<BookVO>> {
        return appDatabase.bookDao().getReadBooksSortedByTitleAsc()
    }

    fun getReadBooksSortedByAuthor(): Flow<List<BookVO>> {
        return appDatabase.bookDao().getReadBooksSortedByAuthor()
    }

    fun getReadBooksSortedByCategory(): Flow<List<BookVO>> {
        return appDatabase.bookDao().getReadBooksSortedByCategory()
    }
}