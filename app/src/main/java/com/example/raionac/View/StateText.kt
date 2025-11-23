package com.example.raionac.View

import  android.widget.Button
import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StateText() {
    var nama by remember { mutableStateOf("") }
    var nim by remember { mutableStateOf("") }
    var condition by remember {mutableStateOf(false)}


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = nama,
            onValueChange = {nama = it},
            label = {Text("Masukkan Nama")}
        )

        Spacer(Modifier.height(20.dp))

        TextField(
            value = nim,
            onValueChange = {nim = it},
            label = {Text("Masukkan NIM")}
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                condition = true
            }
        ) {
            Text("Cek Nama")
        }

        if(condition) {
            AlertDialog(
                title = {
                    Text("Data Mahasiswa")
                },
                text = {
                    Text("Nama: $nama \n NIM: $nim")
                },
                onDismissRequest = {
                    condition = false
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            condition = false
                        }
                    ) {
                        Text("Dismiss")
                    }
                }
            )
        }

    }
}