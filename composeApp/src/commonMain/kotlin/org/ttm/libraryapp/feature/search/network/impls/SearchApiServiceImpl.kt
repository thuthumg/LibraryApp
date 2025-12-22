package org.ttm.libraryapp.feature.search.network.impls

import io.ktor.client.request.get
import org.ttm.libraryapp.core.network.HttpClientProvider
import org.ttm.libraryapp.core.network.LibraryAppError
import org.ttm.libraryapp.core.network.LibraryAppResult
import org.ttm.libraryapp.core.network.safeApiCall
import org.ttm.libraryapp.core.utils.GOOGLE_API_BOOKS
import org.ttm.libraryapp.feature.search.data.vos.GoogleBookVO
import org.ttm.libraryapp.feature.search.data.vos.GoogleBooksListResponse
import org.ttm.libraryapp.feature.search.network.api_service.SearchApiService

class SearchApiServiceImpl : SearchApiService {

    override suspend fun getGoogleBookList(query : String): LibraryAppResult<GoogleBooksListResponse?, LibraryAppError> {
        return safeApiCall {
            HttpClientProvider.httpClient.get("${GOOGLE_API_BOOKS}${query}")
        }
    }
}