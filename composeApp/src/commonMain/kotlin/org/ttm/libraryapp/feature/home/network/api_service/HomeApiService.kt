package org.ttm.libraryapp.feature.home.network.api_service

import org.ttm.libraryapp.core.network.LibraryAppError
import org.ttm.libraryapp.core.network.LibraryAppResult
import org.ttm.libraryapp.feature.home.data.vos.NyTimesListVO
import org.ttm.libraryapp.feature.home.data.vos.NyTimesOverviewVO

interface HomeApiService {

    suspend fun getBookList() : LibraryAppResult<NyTimesOverviewVO?, LibraryAppError>

    suspend fun getBooksByCategory(categoryName: String) : LibraryAppResult<NyTimesListVO?, LibraryAppError>

}