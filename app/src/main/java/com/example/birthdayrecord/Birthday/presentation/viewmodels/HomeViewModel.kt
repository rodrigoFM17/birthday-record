package com.example.birthdayrecord.Birthday.presentation.viewmodels

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.NotificationCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.work.WorkManager
import com.example.birthdayrecord.Birthday.domain.GetAllBirthdaysUseCase
import com.example.birthdayrecord.Birthday.domain.GetBirthdaysByMonthUseCase
import com.example.birthdayrecord.Birthday.domain.GetBirthdaysByWeekUseCase
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import com.example.birthdayrecord.core.data.database.DatabaseProvider
import com.example.birthdayrecord.core.storage.StorageManager
import com.example.birthdayrecord.shared.utils.getCurrentTimestamp
import java.time.Instant

class HomeViewModel(
    context: Context,
    val navigateAdd: () -> Unit,
    val navigateToParticularBirthday: () -> Unit,
    val birthdayStorage: StorageManager<BirthdayEntity>
) : ViewModel() {

    private val getBirthdaysByWeekUseCase = GetBirthdaysByWeekUseCase(context)
    private val getBirthdaysByMonthUseCase = GetBirthdaysByMonthUseCase(context)
    private val getAllBirthdaysUseCase = GetAllBirthdaysUseCase(context)

    private val _birthdays = MutableLiveData<List<BirthdayEntity>?>(null)
    private val _getted = MutableLiveData<Boolean>(false)

    val birthdays : LiveData<List<BirthdayEntity>?> = _birthdays
    val getted = _getted

    private val _workerStatus = MutableLiveData<String>()
    val workerStatus: LiveData<String> get() = _workerStatus

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun getCurrentWeekBirthdays() {
        val birthdays = getBirthdaysByWeekUseCase(Instant.now().toEpochMilli())
        Log.d("DAO", birthdays.size.toString())
        _birthdays.value = birthdays
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun getCurrentMonthBirthdays() {
        val birthdays = getBirthdaysByMonthUseCase()
        _birthdays.value = birthdays
    }

    suspend fun getAllBirthdays() {
        _birthdays.value = getAllBirthdaysUseCase()
    }

    fun goToParticularBirthday(birthday : BirthdayEntity) {
        birthdayStorage.saveInStorage(birthday)
        navigateToParticularBirthday()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun checkBirthdaysForToday(context: Context) {
        val birthdayDAO = DatabaseProvider.getDatabase(context).birthdayDAO()

        val currentTimestamp = getCurrentTimestamp()
        Log.d("NOTIFICATION", currentTimestamp.toString())

        val birthdays = birthdayDAO.getDateBirthdays(currentTimestamp)

        Log.d("NOTIFICATION", birthdays.toString())


        if (birthdays.isEmpty()) {
            showBirthdayNotification("no hay cumple", context)
        }

        birthdays.forEach {
            showBirthdayNotification(it.personName, context)
        }
    }

    fun checkWorkerStatus(context: Context) {
        WorkManager.getInstance(context = context)
            .getWorkInfosForUniqueWorkLiveData("birthday_check")
            .observeForever { workInfos ->
                val info = workInfos.firstOrNull()
                if (info != null) {
                    Log.d("WorkerStatus", "Estado: ${info.state}")
                }
            }
    }

    private fun showBirthdayNotification(name: String, context: Context) {
        val channelId = "notification_channel"
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "birthday", NotificationManager.IMPORTANCE_HIGH)
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setContentTitle("Cumpleaños!")
            .setContentText("Hoy es el cumpleaños de $name")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        manager.notify(System.currentTimeMillis().toInt(), notification)

    }

}