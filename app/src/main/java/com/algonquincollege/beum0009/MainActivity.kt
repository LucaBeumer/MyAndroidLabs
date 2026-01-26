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
import androidx.compose.ui.res.stringResource


class MainActivity : ComponentActivity() {
    val FirstName = "Luca"
    val LastName = "Beumer"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAndroidLabsTheme (content = {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Yellow
                ) { innerPadding ->
                    Greeting(printName(), modifier = Modifier.padding(innerPadding)

                    )
                }
            })
        }
    }
    @Composable
    fun printName(): String {
        return stringResource(R.string.fullName, FirstName, LastName)
    }
}

@Composable

fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.hello, "$name"),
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