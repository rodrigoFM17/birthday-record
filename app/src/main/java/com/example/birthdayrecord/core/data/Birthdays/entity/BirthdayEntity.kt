package com.example.birthdayrecord.core.data.Birthdays.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "birthdays")
data class BirthdayEntity(
    @PrimaryKey
    val id : String,
    @ColumnInfo(name = "person_name")
    val personName : String,
    @ColumnInfo(name = "birthday")
    val birthday : Long
)