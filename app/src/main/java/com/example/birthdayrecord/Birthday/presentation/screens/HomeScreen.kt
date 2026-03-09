package com.example.birthdayrecord.Birthday.presentation.screens

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewModelScope
import androidx.work.WorkManager
import com.example.birthdayrecord.Birthday.presentation.components.BirthdayCard
import com.example.birthdayrecord.Birthday.presentation.viewmodels.HomeViewModel
import com.example.birthdayrecord.shared.components.ButtonColor
import com.example.birthdayrecord.shared.components.CustomButton
import com.example.birthdayrecord.shared.layout.ScaffoldContainer
import com.example.birthdayrecord.shared.utils.getCurrentTimestamp
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel
) {

    var state by remember { mutableStateOf<String>("") }
    val birthdays by homeViewModel.birthdays.observeAsState(emptyList())
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Semana", "Mes", "Todos")

    LaunchedEffect(Unit) {
        WorkManager.getInstance(context = context)
            .getWorkInfosForUniqueWorkLiveData("birthday_check")
            .observe(lifecycleOwner) { workInfos ->
                val info = workInfos.firstOrNull()
                if (info != null) {
                    state = info.state.toString()
                    Log.d("WorkerStatus", "Estado: ${info.state}")
                }
            }
        homeViewModel.viewModelScope.launch {
            homeViewModel.getCurrentWeekBirthdays()
        }
    }

    ScaffoldContainer(
        title = "Birthday Record",
        verticalPad = 40.dp,
        spacing = 20.dp,
        scrolling = true
    ) {

        CustomButton(
            text = "Agregar cumpleaños",
            onClick = homeViewModel.navigateAdd,
            buttonColor = ButtonColor.TERCIARY
        )

        Text(getCurrentTimestamp().toString())
        Text("Estado $state")

        CustomButton(
            text = "check",
            onClick = {
                homeViewModel.viewModelScope.launch {
                    homeViewModel.checkBirthdaysForToday(context)
                }
            }
        )

        TabRow(
            selectedTabIndex = selectedTabIndex,
            modifier = Modifier.fillMaxWidth()
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index},
                    text = { Text(title) }
                )
            }
        }

        when (selectedTabIndex) {
            0 -> LaunchedEffect(Unit) {
                homeViewModel.viewModelScope.launch {
                    homeViewModel.getCurrentWeekBirthdays()
                }
            }
            1 -> LaunchedEffect(Unit) {
                homeViewModel.viewModelScope.launch {
                    homeViewModel.getCurrentMonthBirthdays()
                }
            }
            2 -> LaunchedEffect(Unit) {
                homeViewModel.viewModelScope.launch {
                    homeViewModel.getAllBirthdays()
                }
            }
        }

        if (birthdays != null) {
            for (birthday in birthdays) {
                BirthdayCard(
                    birthday,
                    onTap = { homeViewModel.goToParticularBirthday(birthday) }
                )
            }
        } else {
            Text("es Null")
        }

    }
}