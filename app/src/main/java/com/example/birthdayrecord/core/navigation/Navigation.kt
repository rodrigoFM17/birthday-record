package com.example.birthdayrecord.core.navigation

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.birthdayrecord.Birthday.presentation.screens.HomeScreen
import com.example.birthdayrecord.Birthday.presentation.screens.NewBirthdayScreen
import com.example.birthdayrecord.Birthday.presentation.screens.ParticularBirthdayScreen
import com.example.birthdayrecord.Birthday.presentation.viewmodels.HomeViewModel
import com.example.birthdayrecord.Birthday.presentation.viewmodels.NewBirthdayViewModel
import com.example.birthdayrecord.Birthday.presentation.viewmodels.ParticularBirthdayViewModel
import com.example.birthdayrecord.core.data.Birthdays.entity.BirthdayEntity
import com.example.birthdayrecord.core.storage.StorageManager
import com.google.gson.reflect.TypeToken

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun NavigationWrapper( activity: Activity ) {

    val navController = rememberNavController()
    val context = LocalContext.current

    val birthdayStorage = StorageManager<BirthdayEntity>(
        context,
        storageName = "birthdayStorage",
        type = object : TypeToken<BirthdayEntity>() {}.type
    )

    val newBirthdayViewModel = NewBirthdayViewModel(
        context = context,
        navigateBack = { navController.popBackStack()}
    )
    val homeViewModel = HomeViewModel(
        context = context,
        navigateAdd = {navController.navigate(NewBirthday)},
        navigateToParticularBirthday = {navController.navigate(ParticularBirthday)},
        birthdayStorage = birthdayStorage
    )
    val particularBirthdayViewModel = ParticularBirthdayViewModel(
        context = context,
        birthdayStorage = birthdayStorage,
        navigateBack = {navController.popBackStack()}
    )

    Scaffold {
        NavHost ( navController = navController, startDestination = Home ) {
            composable<Home> {
                HomeScreen(
                    homeViewModel = homeViewModel
                )
            }
            composable<NewBirthday> {
                NewBirthdayScreen(
                    newBirthdayViewModel = newBirthdayViewModel
                )
            }
            composable<ParticularBirthday> {
                ParticularBirthdayScreen(particularBirthdayViewModel)
            }
        }
    }
}