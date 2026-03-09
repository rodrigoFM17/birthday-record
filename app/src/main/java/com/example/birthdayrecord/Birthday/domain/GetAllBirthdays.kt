package com.example.birthdayrecord.Birthday.domain

import android.content.Context
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import com.example.birthdayrecord.core.data.database.DatabaseProvider

class GetAllBirthdaysUseCase (
    context: Context
) {

    private val birthdayDAO = DatabaseProvider.getDatabase(context).birthdayDAO()

    suspend operator fun invoke() : List<BirthdayEntity> {
        return birthdayDAO.getBirthdays().sortedByDescending { it.birthday }
    }
}