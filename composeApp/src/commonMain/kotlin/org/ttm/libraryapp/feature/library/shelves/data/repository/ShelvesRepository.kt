package org.ttm.libraryapp.feature.library.shelves.data.repository

import kotlinx.coroutines.flow.Flow
import org.ttm.libraryapp.core.persistence.AppDatabaseProvider
import org.ttm.libraryapp.feature.library.shelves.data.vos.ShelfVO

object ShelvesRepository {

    val appDatabase = AppDatabaseProvider.appDatabase

        fun getAllShelvesFromDb():  Flow<List<ShelfVO>>{
          return  appDatabase.shelfDao().getAllShelvesFromDb()
        }

    suspend fun insertShelf(shelfVO: ShelfVO){
        appDatabase.shelfDao().insertShelves(shelfVO)
    }


}