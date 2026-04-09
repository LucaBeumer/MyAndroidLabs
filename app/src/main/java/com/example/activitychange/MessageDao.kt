package com.example.activitychange

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete

@Dao
interface MessageDao {

    @Query("SELECT * FROM messages")
    fun getAllMessages(): List<Message>

    @Insert
    fun insertMessage(message: Message)

    @Delete
    fun deleteMessage(message: Message)
}