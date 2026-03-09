package com.example.birthdayrecord.Birthday.presentation.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import java.time.Instant
import java.time.ZoneId

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun BirthdayCard(
    birthday : BirthdayEntity,
    onTap : () -> Unit
) {

    val date = Instant.ofEpochMilli(birthday.birthday)
        .atZone(ZoneId.of("UTC"))
        .toLocalDate()

    Column (
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(10.dp))
            .background(color = MaterialTheme.colorScheme.primaryContainer)
            .padding(10.dp)
            .clickable(
                onClick = onTap
            )

    ) {
        Text(
            text = birthday.personName,
            fontSize = 35.sp,
            lineHeight = 35.sp
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = date.toString(),
            color = MaterialTheme.colorScheme.primary
        )

    }

}