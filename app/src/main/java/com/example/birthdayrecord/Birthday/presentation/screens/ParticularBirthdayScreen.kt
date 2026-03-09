package com.example.birthdayrecord.Birthday.presentation.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewModelScope
import com.example.birthdayrecord.Birthday.presentation.viewmodels.ParticularBirthdayViewModel
import com.example.birthdayrecord.shared.components.ButtonColor
import com.example.birthdayrecord.shared.components.CustomButton
import com.example.birthdayrecord.shared.layout.ScaffoldContainer
import com.example.birthdayrecord.shared.utils.getDateFromTimestamp
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ParticularBirthdayScreen(
    particularBirthdayViewModel: ParticularBirthdayViewModel
) {

    val birthday by particularBirthdayViewModel.birthday.observeAsState( null)

    LaunchedEffect(Unit) {
        particularBirthdayViewModel.getBirthday()
    }

    ScaffoldContainer(
        title = "Cumpleaños",
        verticalPad = 60.dp,
        spacing = 40.dp
    ) {

        if(birthday != null) {

            Text(
                birthday!!.personName,
                fontSize = 40.sp,
                lineHeight = 40.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                getDateFromTimestamp(birthday!!.birthday).toString()
            )

            CustomButton(
                buttonColor = ButtonColor.TERCIARY,
                text = "Eliminar cumpleaños",
                onClick = {
                    particularBirthdayViewModel.viewModelScope.launch {
                        particularBirthdayViewModel.deleteBirthday(birthday!!)
                    }
                }
            )

        } else {
            Text("No existe este cumpleanos")
        }



    }
}