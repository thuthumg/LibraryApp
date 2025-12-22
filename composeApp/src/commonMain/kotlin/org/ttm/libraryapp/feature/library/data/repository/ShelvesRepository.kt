package org.ttm.libraryapp.feature.library.data.repository

import kotlinx.coroutines.flow.Flow
import org.ttm.libraryapp.core.persistence.AppDatabase
import org.ttm.libraryapp.feature.library.data.vos.ShelfVO

class ShelvesRepository(
    private val appDatabase: AppDatabase
) {

    //shelf
        fun getAllShelvesFromDb(): Flow<List<ShelfVO>> {
          return  appDatabase.shelfDao().getAllShelvesFromDb()
        }

    suspend fun insertShelf(shelfVO: ShelfVO){
        appDatabase.shelfDao().insertShelves(shelfVO)
    }


    //shelf detail

    fun getShelfById(shelfId: Int): Flow<List<ShelfVO>> {
       return appDatabase.shelfDao().getShelfById(shelfId)
    }

    suspend fun deleteByShelfId(shelfId: Int){
        return appDatabase.shelfDao().deleteByShelfId(shelfId)
    }

    suspend fun insertShelves(shelfVO: ShelfVO){
        return appDatabase.shelfDao().insertShelves(shelfVO)
    }
}