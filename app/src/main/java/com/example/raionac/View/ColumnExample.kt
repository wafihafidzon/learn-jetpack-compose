package com.example.raionac.View

import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

//@Preview
@Composable
fun ColumnExample(navController: NavController) {
//    Row(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(color = Color.White),
////        horizontalArrangement = Arrangement.Center,
////        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Box(
//            modifier = Modifier
//                .background(color = Color.Blue)
//                .size(70.dp),
//            contentAlignment = Alignment.Center
//        ) {
//            Text(
//                "Halo",
//                color = Color.Yellow,
//                fontSize = 28.sp
//            )
//        }
//        Box(
//            modifier = Modifier
//                .background(color = Color.LightGray)
//                .size(70.dp),
//            contentAlignment = Alignment.Center
//        ) {
//            Text(
//                "Halo",
//                color = Color.Black,
//                fontSize = 28.sp
//            )
//        }
//    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .background(color = Color.Blue)
                .size(150.dp)
//                .padding(20.dp)
                ,
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Halo",
                style = TextStyle(
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold

                ),
                color = Color.Yellow,
                fontSize = 28.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .size(150.dp)
                .clip(shape = RoundedCornerShape(25.dp))
                .background(color = Color.LightGray)
                .border(
                    width = 1.dp,
                    color = Color.Yellow,
                    shape = RoundedCornerShape(25.dp)
                )
            ,

            contentAlignment = Alignment.Center
        ) {
            Text(
                "Halo",
                color = Color.Black,
                fontSize = 28.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { navController.navigate("page2") },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
        ) {
            Text("Selanjutnya")
        }
    }

}