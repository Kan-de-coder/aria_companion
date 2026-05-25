package com.example.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    fun getAllMessages(): Flow<List<ChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessage)

    @Query("DELETE FROM chat_messages")
    suspend fun clearAllMessages()
}

@Dao
interface SmartFlowDao {
    @Query("SELECT * FROM smart_flow_toggles")
    fun getAllToggles(): Flow<List<SmartFlowToggle>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertToggle(toggle: SmartFlowToggle)
}

@Dao
interface EmailDao {
    @Query("SELECT * FROM aria_emails ORDER BY id DESC")
    fun getAllEmails(): Flow<List<AriaEmail>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmail(email: AriaEmail)

    @Query("DELETE FROM aria_emails")
    suspend fun clearAllEmails()
}

@Dao
interface CalendarEventDao {
    @Query("SELECT * FROM aria_calendar_events ORDER BY id ASC")
    fun getAllEvents(): Flow<List<AriaCalendarEvent>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: AriaCalendarEvent)

    @Query("DELETE FROM aria_calendar_events WHERE id = :id")
    suspend fun deleteEvent(id: Int)

    @Query("DELETE FROM aria_calendar_events")
    suspend fun clearAllEvents()
}

@Database(entities = [ChatMessage::class, SmartFlowToggle::class, AriaEmail::class, AriaCalendarEvent::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
    abstract fun smartFlowDao(): SmartFlowDao
    abstract fun emailDao(): EmailDao
    abstract fun calendarEventDao(): CalendarEventDao
}
