package org.ttm.libraryapp.feature.home.network.impls

import io.ktor.client.request.get
import org.ttm.libraryapp.core.network.HttpClientProvider
import org.ttm.libraryapp.core.network.LibraryAppError
import org.ttm.libraryapp.core.network.LibraryAppResult
import org.ttm.libraryapp.core.network.safeApiCall
import org.ttm.libraryapp.core.utils.APIKEY
import org.ttm.libraryapp.core.utils.OVERVIEW
import org.ttm.libraryapp.feature.home.data.vos.NyTimesListVO
import org.ttm.libraryapp.feature.home.data.vos.NyTimesOverviewVO
import org.ttm.libraryapp.feature.home.network.api_service.HomeApiService

object HomeApiServiceImpl : HomeApiService {
    override suspend fun getBookList(): LibraryAppResult<NyTimesOverviewVO? , LibraryAppError>{
        return safeApiCall {
            HttpClientProvider.httpClient.get("${OVERVIEW}api-key=${APIKEY}&published_date=2025-12-14")
        }

    }

    override suspend fun getBooksByCategory(categoryName: String): LibraryAppResult<NyTimesListVO?, LibraryAppError> {
        return safeApiCall { //https://api.nytimes.com/svc/books/v3/lists/2025-02-01/hardcover-fiction.json?api-key=zmA4tA9dkCpZXfQwb3WHeQMfvCyWcTuXZ4P9wBX5XPj4hcDU
            HttpClientProvider.httpClient.get("/svc/books/v3/lists/2025-12-14/${categoryName}.json?api-key=${APIKEY}")
        }
    }
}