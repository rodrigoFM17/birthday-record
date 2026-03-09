package com.example.birthdayrecord.core.workers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.ContextParams
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.birthdayrecord.core.data.database.DatabaseProvider
import com.example.birthdayrecord.shared.utils.getCurrentTimestamp

class BirthdayWorker (
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(
    appContext = context,
    workerParams
) {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun doWork(): Result {
        val birthdayDAO = DatabaseProvider.getDatabase(applicationContext).birthdayDAO()

        val currentTimestamp = getCurrentTimestamp()
        Log.d("NOTIFICATION", currentTimestamp.toString())

        val birthdays = birthdayDAO.getDateBirthdays(currentTimestamp)

        Log.d("NOTIFICATION", birthdays.toString())


        if (birthdays.isEmpty()) {
            showBirthdayNotification("no hay cumple")
        }

        birthdays.forEach {
            showBirthdayNotification(it.personName)
        }

        return Result.success()
    }

    private fun showBirthdayNotification(name: String) {
        val channelId = "notification_channel"
        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "birthday", NotificationManager.IMPORTANCE_HIGH)
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setContentTitle("Cumpleaños!")
            .setContentText("Hoy es el cumpleaños de $name")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        manager.notify(System.currentTimeMillis().toInt(), notification)

    }
}