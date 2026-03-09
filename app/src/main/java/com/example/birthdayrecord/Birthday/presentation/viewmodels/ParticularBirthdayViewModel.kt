package com.example.birthdayrecord.Birthday.presentation.viewmodels

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.birthdayrecord.Birthday.domain.DeleteBirthdayUseCase
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import com.example.birthdayrecord.core.storage.StorageManager

class ParticularBirthdayViewModel (
    context: Context,
    val birthdayStorage: StorageManager<BirthdayEntity>,
    val navigateBack: () -> Unit
) : ViewModel() {

    private val deleteBirthdayUseCase = DeleteBirthdayUseCase(context = context)

    private val _birthday = MutableLiveData<BirthdayEntity?>(null)
    val birthday : LiveData<BirthdayEntity?> = _birthday

    fun getBirthday() {
        _birthday.value = birthdayStorage.getObjectInStorage()
    }

    suspend fun deleteBirthday(birthday : BirthdayEntity) {
        deleteBirthdayUseCase(birthday)
    }
}