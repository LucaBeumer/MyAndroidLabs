package com.algonquincollege.beum0009

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.algonquincollege.beum0009.ui.theme.MyAndroidLabsTheme
import androidx.compose.ui.graphics.Color


class MainActivity : ComponentActivity() {
    val FirstName = "Luca"
    val LastName = "Beumer"
    fun printName(): String{
        return "My first name is: $FirstName, and my last name is: $LastName"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAndroidLabsTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Yellow
                ) { innerPadding ->
                    Greeting(
                        name = printName(),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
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
    MyAndroidLabsTheme {
        Greeting("Android")
    }
}