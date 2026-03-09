package com.example.birthdayrecord.core.workers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import com.example.birthdayrecord.core.data.database.DatabaseProvider
import com.example.birthdayrecord.shared.utils.getCurrentTimestamp
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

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

class BirthdayAlarmaReceiver : BroadcastReceiver() {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onReceive(context: Context, p1: Intent) {


        val birthdayDAO = DatabaseProvider.getDatabase(context).birthdayDAO()

        val currentTimestamp = getCurrentTimestamp()
        Log.d("NOTIFICATION", currentTimestamp.toString())


        CoroutineScope(Dispatchers.IO).launch {
            val birthdays = birthdayDAO.getDateBirthdays(currentTimestamp)

            Log.d("NOTIFICATION", birthdays.toString())


            if (birthdays.isEmpty()) {
                showBirthdayNotification("no hay cumple", context)
            }

            birthdays.forEach {
                showBirthdayNotification(it.personName, context)
            }
        }


    }

}