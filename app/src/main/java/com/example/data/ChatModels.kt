package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sender: String, // "Aria" or "User"
    val content: String,
    val timestamp: String,
    val isUser: Boolean,
    val hasSuggestion: Boolean = false,
    val suggestionTitle: String = "",
    val suggestionBody: String = ""
)

@Entity(tableName = "smart_flow_toggles")
data class SmartFlowToggle(
    @PrimaryKey val key: String,
    val isEnabled: Boolean
)
