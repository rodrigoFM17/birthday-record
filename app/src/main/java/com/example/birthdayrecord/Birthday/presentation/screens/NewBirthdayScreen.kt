package com.example.birthdayrecord.Birthday.presentation.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewModelScope
import com.example.birthdayrecord.Birthday.presentation.viewmodels.NewBirthdayViewModel
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import com.example.birthdayrecord.shared.components.ButtonColor
import com.example.birthdayrecord.shared.components.CustomButton
import com.example.birthdayrecord.shared.components.CustomTextField
import com.example.birthdayrecord.shared.layout.ScaffoldContainer
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewBirthdayScreen(
    newBirthdayViewModel: NewBirthdayViewModel,
) {

    val name by newBirthdayViewModel.name.observeAsState("")
    val date by newBirthdayViewModel.date.observeAsState(null)
    val openDialog = remember { mutableStateOf(false) }
    val selectedDate = remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(
        yearRange = 1900..LocalDate.now().year
    )

    ScaffoldContainer(
        title = "Agregar nuevo cumpleaños",
        verticalPad = 40.dp,
    ) {

        Spacer(modifier = Modifier.height(20.dp))
        CustomTextField(
            label = "Nombre",
            value = name,
            onValueChange = newBirthdayViewModel::onChangeName
        )
        Spacer(modifier = Modifier.height(20.dp))
        CustomButton(
            text = if (!selectedDate.value) "Seleccione la fecha" else "Cambiar fecha",
            onClick = {openDialog.value = true},
            buttonColor = ButtonColor.TERCIARY
        )
        Spacer(modifier = Modifier.height(20.dp))

        datePickerState.selectedDateMillis?.let { millis ->
            val selectedDate = Instant.ofEpochMilli(millis)
                .atZone(ZoneId.of("UTC"))
                .toLocalDate()
            Text(
                text = selectedDate.toString(),
                fontSize = 50.sp
            )
        }

        if(openDialog.value){
            DatePickerDialog(
                onDismissRequest = {openDialog.value = false},

                confirmButton = {
                    TextButton( onClick = {
                        openDialog.value = false
                        datePickerState.selectedDateMillis?.let { millis ->
//                            val date = Instant.ofEpochMilli(millis)
//                                .atZone(ZoneId.systemDefault())
//                                .toLocalDate()
                            newBirthdayViewModel.onChangeDate(millis)
                            selectedDate.value = true
                        }
                    }) {
                        Text("Confirmar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {openDialog.value = false}) {
                        Text("Cancelar")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Spacer(modifier = Modifier.height(80.dp))

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ) {
            CustomButton(
                text = "Cancelar",
                onClick = newBirthdayViewModel.navigateBack,
                buttonColor = ButtonColor.SECONDARY
            )
            Spacer(modifier = Modifier.height(20.dp))
            CustomButton(
                disabled = name == "" && date == null,
                text = "Guardar",
                onClick = {
                    newBirthdayViewModel.viewModelScope.launch {
                        newBirthdayViewModel.saveBirthday(BirthdayEntity(
                            id = UUID.randomUUID().toString(),
                            personName = name,
                            birthday = date ?: 1000
                        ))
                    }
                }
            )
        }



    }
}