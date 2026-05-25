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

@Entity(tableName = "aria_emails")
data class AriaEmail(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sender: String,
    val subject: String,
    val body: String,
    val timestamp: String,
    val isRead: Boolean = false
)

@Entity(tableName = "aria_calendar_events")
data class AriaCalendarEvent(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val dateTime: String,
    val description: String,
    val priority: String = "Medium" // "High", "Medium", "Low"
)
