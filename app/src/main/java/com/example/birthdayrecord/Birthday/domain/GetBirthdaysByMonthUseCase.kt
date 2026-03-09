package com.example.birthdayrecord.Birthday.domain

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import com.example.birthdayrecord.core.data.database.DatabaseProvider
import com.example.birthdayrecord.shared.utils.getCurrentDate
import com.example.birthdayrecord.shared.utils.getDateFromTimestamp

class GetBirthdaysByMonthUseCase(
    context: Context
) {

    private val birthdayDAO = DatabaseProvider.getDatabase(context).birthdayDAO()

    @RequiresApi(Build.VERSION_CODES.O)
    suspend operator fun invoke() : List<BirthdayEntity> {

        val currentDate = getCurrentDate()
        val currentMonthIndex = currentDate.month.value

        val birthdays = birthdayDAO.getBirthdays()

        return birthdays.filter {
            val birthdayDate = getDateFromTimestamp(it.birthday)
            birthdayDate.month.value == currentMonthIndex
        }.sortedByDescending { it.birthday }

    }
}