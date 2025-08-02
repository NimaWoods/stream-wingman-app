package com.example.streamwingman.data

import java.sql.Timestamp

data class ChatMessage(
    val sender: Chatter,
    val content: String,
    val timestamp: Timestamp
)