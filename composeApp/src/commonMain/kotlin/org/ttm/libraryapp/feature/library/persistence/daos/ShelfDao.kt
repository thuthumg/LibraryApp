package org.ttm.libraryapp.feature.library.persistence.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.ttm.libraryapp.feature.library.data.vos.ShelfVO

@Dao
interface ShelfDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
   suspend fun insertShelves(
        shelfVO: ShelfVO
    )

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllShelves(
        shelfVOList: List<ShelfVO>
    )

    @Query("SELECT * FROM shelves")
    fun getAllShelvesFromDb(): Flow<List<ShelfVO>>

    @Query("SELECT * FROM shelves where id = :shelfId")
    fun getShelfById(shelfId: Int): Flow<List<ShelfVO>>

    @Query("DELETE FROM shelves WHERE id = :shelfId")
    suspend fun deleteByShelfId(shelfId: Int)



}
