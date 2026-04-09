package com.example.activitychange

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import java.time.LocalTime
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

class MainActivity : ComponentActivity() {

    private lateinit var repository: MessageRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        repository = MessageRepository(this)

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ChatScreen(repository)
                }
            }
        }
    }
}


@Composable
fun ChatScreen(repository: MessageRepository) {

    var messages by remember { mutableStateOf(listOf<Message>()) }
    var selectedMessage by remember { mutableStateOf<Message?>(null) }

    val scope = rememberCoroutineScope()

    var text by remember { mutableStateOf("") }

    fun displayData() {
        scope.launch {
            messages = repository.getAllMessages()
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun addMessage(messageType: String) {

        val messageText = text.trim()

        if (messageText.isNotEmpty()) {

            val currentTime = LocalTime.now().toString()

            scope.launch {
                repository.insertMessage(
                    Message(
                        text = messageText,
                        time = currentTime,
                        type = messageType
                    )
                )

                text = ""
                displayData()
            }
        }
    }

    LaunchedEffect(Unit) { displayData() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter Message") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Button(
                onClick = { addMessage("send") },
                modifier = Modifier.weight(1f)
            ) {
                Text("Send")
            }

            Button(
                onClick = { addMessage("receive") },
                modifier = Modifier.weight(1f)
            ) {
                Text("Receive")
            }
        }

        Divider()

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) {

            items(messages) { message ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    onClick = { selectedMessage = message }
                ) {

                    Column(
                        modifier = Modifier.padding(10.dp)
                    ) {

                        Text(message.text)

                        Text(
                            "${message.time} (${message.type})",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        selectedMessage?.let { message ->

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {

                    Text(
                        text = "Details",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text("Message: ${message.text}")
                    Text("Time: ${message.time}")
                    Text("Type: ${message.type}")

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            scope.launch {
                                repository.deleteMessage(message)
                                selectedMessage = null
                                displayData()
                            }
                        }
                    ) {
                        Text("Remove")
                    }

                    Button(
                        onClick = { selectedMessage = null }
                    ) {
                        Text("Close")
                    }
                }
            }
        }
    }
}