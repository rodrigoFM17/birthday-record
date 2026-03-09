package com.example.birthdayrecord.shared.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@RequiresApi(Build.VERSION_CODES.O)
fun getCurrentTimestamp() : Long {
    val currentDate = getCurrentDate()
    return getTimestampFromDate(currentDate)
}

@RequiresApi(Build.VERSION_CODES.O)
fun getCurrentDate() : LocalDate {
    return LocalDate.now()
}

@RequiresApi(Build.VERSION_CODES.O)
fun getDateFromTimestamp(timestamp: Long) : LocalDate {
    return Instant.ofEpochMilli(timestamp)
        .atZone(ZoneId.of("UTC"))
        .toLocalDate()
}

@RequiresApi(Build.VERSION_CODES.O)
fun getTimestampFromDate(date : LocalDate) : Long {
    return date
        .atStartOfDay(ZoneId.of("UTC"))
        .toInstant()
        .toEpochMilli()
}