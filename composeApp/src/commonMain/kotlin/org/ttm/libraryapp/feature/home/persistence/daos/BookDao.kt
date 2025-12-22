package org.ttm.libraryapp.feature.home.persistence.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.ttm.libraryapp.feature.home.data.vos.BookVO

@Dao
interface BookDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(bookVO: BookVO)

    @Query("SELECT * FROM books ")
    fun getAllBooksFromDb(): Flow<List<BookVO>>

    @Query("SELECT * FROM books where id == :bookId")
    fun getBookById(bookId: Int): Flow<List<BookVO>>
    @Query("DELETE FROM books")
    suspend fun deleteAllBook()

    @Query("SELECT * FROM books ORDER BY title COLLATE NOCASE ASC")
    fun getReadBooksSortedByTitleAsc():  Flow<List<BookVO>>

    @Query("SELECT * FROM books ORDER BY author")
    fun getReadBooksSortedByAuthor():  Flow<List<BookVO>>

    @Query("SELECT * FROM books ORDER BY category_name")
    fun getReadBooksSortedByCategory(): Flow<List<BookVO>>

//    @Query("SELECT * FROM books where category_name like :categoryName")
//    fun getReadBooksSortedByCategory(categoryName: String): Flow<List<BookVO>>
//
//    @Query("DELETE FROM books where id = :bookId")
//    suspend fun deleteReadBooksById(bookId: Int)

}

