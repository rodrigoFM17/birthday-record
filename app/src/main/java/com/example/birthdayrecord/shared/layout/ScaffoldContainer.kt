package com.example.birthdayrecord.shared.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ScaffoldContainer(
    title : String,
    horizontalPad : Dp = 20.dp,
    verticalPad : Dp = 20.dp,
    spacing: Dp = 0.dp,
    scrolling : Boolean = false,
    content: @Composable () -> Unit,
) {

    var columnModifier = Modifier
        .fillMaxSize()

    if(scrolling)
        columnModifier = columnModifier.verticalScroll(rememberScrollState())


    Scaffold(
        modifier = Modifier
        .padding(
            horizontal = horizontalPad,
            vertical = verticalPad
        ),

    ) { innerPadding ->
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(space = spacing),
            modifier = columnModifier.padding(innerPadding)
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = MaterialTheme.typography.titleLarge.fontSize
            )
            content()
        }

    }
}