package com.example.birthdayrecord.Birthday.domain

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import com.example.birthdayrecord.core.data.database.DatabaseProvider
import com.example.birthdayrecord.shared.utils.getDateFromTimestamp
import com.example.birthdayrecord.shared.utils.getTimestampFromDate
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class GetBirthdaysByWeekUseCase(context : Context) {

    private val birthdayDAO = DatabaseProvider.getDatabase(context).birthdayDAO()

    @RequiresApi(Build.VERSION_CODES.O)
    suspend operator fun invoke(date : Long) : List<BirthdayEntity> {

        val currentDate = getDateFromTimestamp(date)
        Log.d("TIME", currentDate.dayOfWeek.value.toString())

        val daysOfCurrentWeek = mutableListOf<LocalDate>()
        val currentDateIndex = currentDate.dayOfWeek.value
        val daysBefore = currentDateIndex - 1
        val daysAfter = 7 - currentDateIndex

        for ( i in 1..daysBefore) {
            val dateBefore = currentDate.minusDays(i.toLong())
            daysOfCurrentWeek.add(dateBefore)
        }
        daysOfCurrentWeek.add(currentDate)
        for (i in 1..daysAfter) {
            val dateAfter = currentDate.plusDays(i.toLong())
            daysOfCurrentWeek.add(dateAfter)
        }

        var birthdays = listOf<BirthdayEntity>()
        for (day in daysOfCurrentWeek) {
            val birthdaysGetted = birthdayDAO.getDateBirthdays(getTimestampFromDate(day))
            birthdays = birthdays + birthdaysGetted
        }

        return birthdays.sortedByDescending { it.birthday }
    }


}