package org.ttm.libraryapp.feature.home.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.ttm.libraryapp.core.network.LibraryAppErrorEnums
import org.ttm.libraryapp.core.network.onError
import org.ttm.libraryapp.core.network.onSuccess
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.core.persistence.AppDatabaseProvider
import org.ttm.libraryapp.feature.home.data.vos.BookListVO
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.home.network.api_service.HomeApiService
import org.ttm.libraryapp.feature.home.network.impls.HomeApiServiceImpl

class HomeRepository(
    private val homeApiService: HomeApiService,
    private val appDatabase: AppDatabase
) {

//    val appDatabase = AppDatabaseProvider.appDatabase
//    val homeApiService: HomeApiService = HomeApiServiceImpl

    suspend fun getBookList(
        onSuccess: (List<BookListVO>, String) -> Unit,
        onFailure: (String, LibraryAppErrorEnums?) -> Unit
    )= withContext(Dispatchers.IO){
        homeApiService.getBookList()
            .onSuccess {
                onSuccess(it?.results?.lists ?: listOf(),it?.results?.publishedDate.toString())
            }
            .onError {error ->
                onFailure(error.error,error.errorType)
            }
    }

    suspend fun getBooksByCategory(categoryName: String,
                                   onSuccess: (List<BookVO>) -> Unit,
                                   onFailure: (String, LibraryAppErrorEnums?) -> Unit)= withContext(Dispatchers.IO){
        homeApiService.getBooksByCategory(categoryName)
            .onSuccess {
                onSuccess(it?.results?.books ?: listOf())
            }
            .onError {error ->
                onFailure(error.error,error.errorType)
            }
    }

    suspend fun insertBook(bookVO: BookVO){
        appDatabase.bookDao().insertBook(bookVO)
    }

    fun getReadBooksFromDb(): Flow<List<BookVO>> {
       return appDatabase.bookDao().getAllBooksFromDb()
    }
}