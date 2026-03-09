package com.example.birthdayrecord.core.data.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    private var database: Database? = null

    fun getDatabase(ctx: Context): Database {
        if (database == null) {
            database = Room.databaseBuilder(
                ctx.applicationContext,
                Database::class.java,
                "app_database",
            ).fallbackToDestructiveMigration()
                .build()
        }
        return database!!
    }

    fun destroyDatabase() {
        database = null
    }
}