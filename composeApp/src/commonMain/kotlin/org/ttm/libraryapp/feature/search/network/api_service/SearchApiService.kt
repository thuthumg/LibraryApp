package org.ttm.libraryapp.feature.search.network.api_service

import org.ttm.libraryapp.core.network.LibraryAppError
import org.ttm.libraryapp.core.network.LibraryAppResult
import org.ttm.libraryapp.feature.search.data.vos.GoogleBooksListResponse

interface SearchApiService {

    suspend fun getGoogleBookList(query : String) : LibraryAppResult<GoogleBooksListResponse?, LibraryAppError>
}
