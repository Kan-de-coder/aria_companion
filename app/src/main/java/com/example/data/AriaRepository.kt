package com.example.data

import kotlinx.coroutines.flow.Flow

class AriaRepository(
    private val chatDao: ChatDao,
    private val smartFlowDao: SmartFlowDao,
    private val emailDao: EmailDao,
    private val calendarEventDao: CalendarEventDao
) {
    val allMessages: Flow<List<ChatMessage>> = chatDao.getAllMessages()
    val allToggles: Flow<List<SmartFlowToggle>> = smartFlowDao.getAllToggles()
    val allEmails: Flow<List<AriaEmail>> = emailDao.getAllEmails()
    val allEvents: Flow<List<AriaCalendarEvent>> = calendarEventDao.getAllEvents()

    suspend fun insertMessage(message: ChatMessage) {
        chatDao.insertMessage(message)
    }

    suspend fun clearMessages() {
        chatDao.clearAllMessages()
    }

    suspend fun saveToggle(toggle: SmartFlowToggle) {
        smartFlowDao.insertToggle(toggle)
    }

    suspend fun insertEmail(email: AriaEmail) {
        emailDao.insertEmail(email)
    }

    suspend fun clearEmails() {
        emailDao.clearAllEmails()
    }

    suspend fun insertEvent(event: AriaCalendarEvent) {
        calendarEventDao.insertEvent(event)
    }

    suspend fun deleteEvent(id: Int) {
        calendarEventDao.deleteEvent(id)
    }

    suspend fun clearEvents() {
        calendarEventDao.clearAllEvents()
    }
}
