package com.example.examplecompose.View

import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

//@Preview
@Composable
fun RowExample(navController: NavController) {
    Column(
        modifier = Modifier
//            .fillMaxWidth()
            .fillMaxSize()
//            .wrapContentHeight()  // tinggi hanya sesuai konten
            .background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Row(
            modifier = Modifier
//                .fillMaxSize()
                .fillMaxWidth()
                .background(color = Color.White),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .background(color = Color.Black)
                    .size(100.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Box 1", color = Color.Yellow, fontSize = 29.sp
                )
            }

            Spacer(modifier = Modifier.width(20.dp))

            Box(
                modifier = Modifier
                    .background(color = Color.Green)
                    .size(100.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Box 2", color = Color.Yellow, fontSize = 29.sp
                )
            }

        }

            Button(
                onClick = { navController.navigate("page1") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Text("Back")
            }

//        Spacer(modifier = Modifier.height(30.dp))

    }

}