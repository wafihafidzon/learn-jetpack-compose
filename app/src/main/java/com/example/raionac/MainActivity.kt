package com.example.raionac

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examplecompose.View.RowExample
import com.example.raionac.View.ColumnExample
import com.example.raionac.View.StateExample
import com.example.raionac.View.StateText
import com.example.raionac.View.cardExample
import com.example.raionac.View.lazyColumnExample
import com.example.raionac.ui.theme.RaionAcTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StateText()
//            navigation(navController = rememberNavController())
        }
    }

    @Composable
    fun navigation(navController: NavHostController) {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = "page1"){
            composable("page1") { ColumnExample(navController) }
            composable("page2") { RowExample(navController) }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RaionAcTheme {
        Greeting("Android")
    }
}