package com.example.raionac.View

import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview

fun cardExample() {
    Card(
        modifier = Modifier
            .height(100.dp)
    ) { }
}