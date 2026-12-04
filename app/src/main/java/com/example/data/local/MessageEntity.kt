package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val ideaId: Long,
    val senderName: String,
    val senderEmail: String,
    val senderRole: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)
