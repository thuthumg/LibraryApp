package org.ttm.libraryapp.feature.library.shelves.data.repository

import kotlinx.coroutines.flow.Flow
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.feature.library.shelves.data.vos.ShelfVO

class ShelvesRepository(
    private val appDatabase: AppDatabase
) {

        fun getAllShelvesFromDb():  Flow<List<ShelfVO>>{
          return  appDatabase.shelfDao().getAllShelvesFromDb()
        }

    suspend fun insertShelf(shelfVO: ShelfVO){
        appDatabase.shelfDao().insertShelves(shelfVO)
    }


}