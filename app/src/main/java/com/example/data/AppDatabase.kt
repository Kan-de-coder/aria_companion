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

@Database(entities = [ChatMessage::class, SmartFlowToggle::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
    abstract fun smartFlowDao(): SmartFlowDao
}
