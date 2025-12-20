package org.ttm.libraryapp.core.persistence

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

actual class DatabaseFactory(
    val context: Context
){
    actual fun create(): RoomDatabase.Builder<AppDatabase>{
        val dbFile = context.getDatabasePath("library_app.db")

        return Room.databaseBuilder<AppDatabase>(
            context = context,
            name = dbFile.absolutePath
        )
    }
}