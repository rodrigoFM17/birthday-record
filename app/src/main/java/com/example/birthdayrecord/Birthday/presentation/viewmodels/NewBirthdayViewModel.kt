package com.example.birthdayrecord.Birthday.presentation.viewmodels

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.birthdayrecord.Birthday.domain.SaveBirthdayUseCase
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity

class NewBirthdayViewModel(
    context : Context,
    val navigateBack: () -> Unit,
) : ViewModel() {
    private val saveBirthdayUseCase = SaveBirthdayUseCase(context)
    private val _name = MutableLiveData<String>("")
    private val _date = MutableLiveData<Long?>(null)

    val name : LiveData<String> = _name
    val date : LiveData<Long?> = _date

    fun onChangeName(value : String) {
        _name.value = value
    }

    fun onChangeDate(value : Long) {
        _date.value = value
    }

    suspend fun saveBirthday(birthday : BirthdayEntity) {
        saveBirthdayUseCase(birthday)
        navigateBack()
    }
}