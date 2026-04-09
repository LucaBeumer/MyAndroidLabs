package com.example.activitychange

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MessageRepository(context: Context) {

    private val db = AppDatabase.getInstance(context)
    private val dao = db.messageDao()

    suspend fun getAllMessages(): List<Message> = withContext(Dispatchers.IO){
        dao.getAllMessages()
    }

    suspend fun insertMessage(message: Message) = withContext(Dispatchers.IO){
        dao.insertMessage(message)
    }

    suspend fun deleteMessage(message: Message) = withContext(Dispatchers.IO){
        dao.deleteMessage(message)
    }
}