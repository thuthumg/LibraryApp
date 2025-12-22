package org.ttm.libraryapp.feature.search.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import org.ttm.libraryapp.core.network.LibraryAppErrorEnums
import org.ttm.libraryapp.core.network.onError
import org.ttm.libraryapp.core.network.onSuccess
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.feature.home.data.vos.BookVO
import org.ttm.libraryapp.feature.search.data.vos.GoogleBookVO
import org.ttm.libraryapp.feature.search.network.api_service.SearchApiService

class SearchRepository(
    private val searchApiService: SearchApiService,
    private val appDatabase: AppDatabase
) {


    suspend fun getGoogleBookList(
        query: String,
        onSuccess: (List<GoogleBookVO>) -> Unit,
        onFailure: (String, LibraryAppErrorEnums?) -> Unit
    )= withContext(Dispatchers.IO){
        searchApiService.getGoogleBookList(query)
            .onSuccess {
                onSuccess(it?.items ?: listOf())
            }
            .onError {error ->
                onFailure(error.error,error.errorType)
            }
    }


    suspend fun insertBook(bookVO: BookVO){
        appDatabase.bookDao().insertBook(bookVO)
    }
}