package org.ttm.libraryapp.feature.library.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.library.data.vos.ShelfVO

class BooksRepository(
  private  val appDatabase : AppDatabase
) {
    //Books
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

    //Add To Shelves

    fun getAllShelvesFromDb(): Flow<List<ShelfVO>>{
        return appDatabase.shelfDao().getAllShelvesFromDb()
    }

    fun getBookById(bookVOId: Int): Flow<List<BookVO>>{
        return appDatabase.bookDao().getBookById(bookVOId)
    }

    suspend fun insertAllShelves(shelves: List<ShelfVO>){
        appDatabase.shelfDao().insertAllShelves(shelves)
    }


}