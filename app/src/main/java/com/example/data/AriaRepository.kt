package com.example.data

import kotlinx.coroutines.flow.Flow

class AriaRepository(
    private val chatDao: ChatDao,
    private val smartFlowDao: SmartFlowDao
) {
    val allMessages: Flow<List<ChatMessage>> = chatDao.getAllMessages()
    val allToggles: Flow<List<SmartFlowToggle>> = smartFlowDao.getAllToggles()

    suspend fun insertMessage(message: ChatMessage) {
        chatDao.insertMessage(message)
    }

    suspend fun clearMessages() {
        chatDao.clearAllMessages()
    }

    suspend fun saveToggle(toggle: SmartFlowToggle) {
        smartFlowDao.insertToggle(toggle)
    }
}
