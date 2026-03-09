package com.example.birthdayrecord.core.data.Birthdays.DAO

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity

@Dao
interface BirthdayDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBirthday(birthday : BirthdayEntity)

    @Query("SELECT * FROM birthdays")
    suspend fun getBirthdays() : List<BirthdayEntity>

    @Query("SELECT * FROM birthdays where birthday = :date")
    suspend fun getDateBirthdays(date : Long) : List<BirthdayEntity>

    @Query("SELECT * FROM birthdays where id = :birthdayId")
    suspend fun getBirthdayById(birthdayId : String) : BirthdayEntity

    @Delete()
    suspend fun deleteBirthday(birthday: BirthdayEntity)


}