package org.ttm.libraryapp.feature.library.books.data

import kotlinx.coroutines.flow.Flow
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.feature.home.data.vos.BookVO

class BooksRepository(
  private  val appDatabase : AppDatabase
) {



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