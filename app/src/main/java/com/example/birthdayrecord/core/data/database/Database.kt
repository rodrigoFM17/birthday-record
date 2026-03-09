package com.example.birthdayrecord.core.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.birthdayrecord.core.data.Birthdays.DAO.BirthdayDAO
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity

@Database(
    entities = [
        BirthdayEntity::class
    ],
    version = 1
)
abstract class Database : RoomDatabase() {
    abstract fun birthdayDAO() : BirthdayDAO
}