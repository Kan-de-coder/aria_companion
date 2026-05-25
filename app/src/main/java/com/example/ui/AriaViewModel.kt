package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.BuildConfig
import com.example.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

class AriaViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("aria_prefs", android.content.Context.MODE_PRIVATE)

    private val _customApiKey = MutableStateFlow(prefs.getString("custom_api_key", "") ?: "")
    val customApiKey: StateFlow<String> = _customApiKey

    fun saveCustomApiKey(key: String) {
        prefs.edit().putString("custom_api_key", key.trim()).apply()
        _customApiKey.value = key.trim()
    }

    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java, "aria-database"
    ).fallbackToDestructiveMigration().build()

    private val repository = AriaRepository(db.chatDao(), db.smartFlowDao())

    // UI Observables: Room Databased
    val chatMessages = repository.allMessages.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val smartFlowToggles = repository.allToggles.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // UI State Observables: Live
    private val _isThinking = MutableStateFlow(false)
    val isThinking: StateFlow<Boolean> = _isThinking

    private val _sentiment = MutableStateFlow("Calm")
    val sentiment: StateFlow<String> = _sentiment

    // Emotional Spectrum: State flows
    private val _joyProgress = MutableStateFlow(0.82f)
    val joyProgress: StateFlow<Float> = _joyProgress

    private val _calmProgress = MutableStateFlow(0.64f)
    val calmProgress: StateFlow<Float> = _calmProgress

    private val _stressProgress = MutableStateFlow(0.12f)
    val stressProgress: StateFlow<Float> = _stressProgress

    private val _curiosityProgress = MutableStateFlow(0.94f)
    val curiosityProgress: StateFlow<Float> = _curiosityProgress

    // Form inputs
    private val _textInput = MutableStateFlow("")
    val textInput: StateFlow<String> = _textInput

    init {
        // Pre-populate if empty, safely and only once on start via robust background checking
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val existing = repository.allMessages.first()
                if (existing.isEmpty()) {
                    prepopulateDatabase()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private suspend fun prepopulateDatabase() = withContext(Dispatchers.IO) {
        try {
            repository.insertMessage(
                ChatMessage(
                    sender = "Aria",
                    content = "Hello! I noticed you seemed a bit overwhelmed earlier when talking about your upcoming project meeting. How are you feeling now?",
                    timestamp = "10:15 AM",
                    isUser = false
                )
            )

            repository.insertMessage(
                ChatMessage(
                    sender = "User",
                    content = "Honestly, I'm still a little stressed. I haven't had time to draft the summary email for the team yet.",
                    timestamp = "10:16 AM",
                    isUser = true
                )
            )

            repository.insertMessage(
                ChatMessage(
                    sender = "Aria",
                    content = "I've analyzed our previous notes. I can draft a professional summary for the \"Project Orion\" meeting and send it to your team for you. Would you like to review the draft?",
                    timestamp = "10:17 AM",
                    isUser = false,
                    hasSuggestion = true,
                    suggestionTitle = "Suggested Action",
                    suggestionBody = "I've analyzed our previous notes. I can draft a professional summary for the \"Project Orion\" meeting and send it to your team for you. Would you like to review the draft?"
                )
            )

            // Toggles pre-population
            repository.saveToggle(SmartFlowToggle("Email", true))
            repository.saveToggle(SmartFlowToggle("Messaging (WhatsApp)", false))
            repository.saveToggle(SmartFlowToggle("Calendar", true))
            repository.saveToggle(SmartFlowToggle("Web Browsing", false))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun onTextChanged(text: String) {
        _textInput.value = text
    }

    fun toggleSmartFlow(key: String, isEnabled: Boolean) {
        viewModelScope.launch {
            repository.saveToggle(SmartFlowToggle(key, isEnabled))
        }
    }

    fun resetAllSmartFlow() {
        viewModelScope.launch {
            repository.saveToggle(SmartFlowToggle("Email", true))
            repository.saveToggle(SmartFlowToggle("Messaging (WhatsApp)", true))
            repository.saveToggle(SmartFlowToggle("Calendar", true))
            repository.saveToggle(SmartFlowToggle("Web Browsing", true))
        }
    }

    fun adjustSpectrum(type: String, value: Float) {
        when (type) {
            "Joy" -> _joyProgress.value = value
            "Calm" -> _calmProgress.value = value
            "Stress" -> _stressProgress.value = value
            "Curiosity" -> _curiosityProgress.value = value
        }
    }

    fun setSentiment(sentimentName: String) {
        _sentiment.value = sentimentName
    }

    fun executeReviewDraftAction() {
        viewModelScope.launch {
            _isThinking.value = true
            delay(1500)
            _isThinking.value = false
            val time = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            repository.insertMessage(
                ChatMessage(
                    sender = "Aria",
                    content = """
                        Here is the draft for "Project Orion" summary:
                        
                        Subject: Project Orion - Executive Assembly Summary
                        
                        Dear Team,
                        Following our latest product workshop, we have finalized the principal milestones for Orion Phase 1. Complete wireframes are slated for approval on Friday, and user testing will commence early next week.
                        
                        Please review and share suggestions!
                        Best,
                        Aria
                    """.trimIndent(),
                    timestamp = time,
                    isUser = false
                )
            )
            // Modify spectrum
            _calmProgress.value = 0.85f
            _stressProgress.value = 0.05f
            _sentiment.value = "Relaxed"
        }
    }

    fun declineSuggestion() {
        viewModelScope.launch {
            val time = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            repository.insertMessage(
                ChatMessage(
                    sender = "Aria",
                    content = "Understood. I will hold off on drafting for now. Take all the time you need, I am here.",
                    timestamp = time,
                    isUser = false
                )
            )
            _stressProgress.value = 0.20f
        }
    }

    fun sendMessage() {
        val query = _textInput.value.trim()
        if (query.isEmpty()) return

        _textInput.value = ""

        viewModelScope.launch {
            val formatter = SimpleDateFormat("hh:mm a", Locale.getDefault())
            val userTime = formatter.format(Date())

            // Add User message
            repository.insertMessage(
                ChatMessage(
                    sender = "User",
                    content = query,
                    timestamp = userTime,
                    isUser = true
                )
            )

            // Dynamic thinking state
            _isThinking.value = true

            // Trigger intelligence updates
            adjustSpectrumByQuery(query)

            // Async call for AI response
            _sentiment.value = "Thinking..."
            val responseText = safeCallGemini(query)
            _isThinking.value = false

            val aiTime = formatter.format(Date())
            repository.insertMessage(
                ChatMessage(
                    sender = "Aria",
                    content = responseText,
                    timestamp = aiTime,
                    isUser = false
                )
            )

            // Re-evaluate sentiment based on dialogue outcomes
            setDynamicSentiment()
        }
    }

    private fun adjustSpectrumByQuery(query: String) {
        val q = query.lowercase()
        if (q.contains("stress") || q.contains("anxious") || q.contains("tired") || q.contains("overwhelm")) {
            _stressProgress.value = (_stressProgress.value + 0.15f).coerceAtMost(1.0f)
            _calmProgress.value = (_calmProgress.value - 0.10f).coerceAtLeast(0.0f)
        } else if (q.contains("learn") || q.contains("why") || q.contains("how") || q.contains("quantum") || q.contains("biology")) {
            _curiosityProgress.value = (_curiosityProgress.value + 0.10f).coerceAtMost(1.0f)
            _joyProgress.value = (_joyProgress.value + 0.05f).coerceAtMost(1.0f)
        } else if (q.contains("happy") || q.contains("great") || q.contains("good") || q.contains("joke")) {
            _joyProgress.value = (_joyProgress.value + 0.15f).coerceAtMost(1.0f)
            _stressProgress.value = (_stressProgress.value - 0.15f).coerceAtLeast(0.0f)
            _calmProgress.value = (_calmProgress.value + 0.10f).coerceAtMost(1.0f)
        }
    }

    private fun setDynamicSentiment() {
        val stress = _stressProgress.value
        val calm = _calmProgress.value
        _sentiment.value = when {
            stress > 0.40f -> "Overwhelmed"
            calm > 0.70f -> "Calm"
            _joyProgress.value > 0.80f -> "Harmonious"
            else -> "Reflective"
        }
    }

    private suspend fun safeCallGemini(prompt: String): String = withContext(Dispatchers.IO) {
        var apiKey = _customApiKey.value.trim()
        if (apiKey.isBlank()) {
            apiKey = BuildConfig.GEMINI_API_KEY
        }
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY" || apiKey == "GEMINI_API_KEY") {
            delay(1000) // Replicate biological reasoning latency
            return@withContext simulatedLocalResponse(prompt)
        }

        val modelsToTry = listOf("gemini-2.0-flash", "gemini-1.5-flash", "gemini-1.5-pro")
        val client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()

        val jsonBody = JSONObject().apply {
            put("contents", org.json.JSONArray().apply {
                put(JSONObject().apply {
                    put("parts", org.json.JSONArray().apply {
                        put(JSONObject().apply {
                            put("text", "You are Aria, a friendly, extremely empathetic, elegant, and intelligent Emotional companion AI. Respond briefly (1-3 sentences) with understanding to user input: $prompt")
                        })
                    })
                })
            })
        }
        val mediaType = "application/json; charset=utf-8".toMediaType()
        val requestBody = jsonBody.toString().toRequestBody(mediaType)

        for (model in modelsToTry) {
            try {
                val request = Request.Builder()
                    .url("https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent?key=$apiKey")
                    .post(requestBody)
                    .build()

                val response = client.newCall(request).execute()
                if (response.isSuccessful) {
                    val resString = response.body?.string() ?: ""
                    val jsonObj = JSONObject(resString)
                    val candidates = jsonObj.getJSONArray("candidates")
                    val content = candidates.getJSONObject(0).getJSONObject("content")
                    val parts = content.getJSONArray("parts")
                    val text = parts.getJSONObject(0).getString("text")
                    if (text.isNotBlank()) {
                        return@withContext text
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        // Fallback to local response if all models fail or throw connection exception
        simulatedLocalResponse(prompt)
    }

    private fun simulatedLocalResponse(prompt: String): String {
        val p = prompt.lowercase()
        return when {
            p.contains("hello") || p.contains("hi") || p.contains("hey") -> {
                "Hello! I am right here with you. I'm keeping a close eye on your state. How are you processing things now?"
            }
            p.contains("joke") -> {
                "Why don't scientists trust atoms? Because they make up everything! 🌌 Hope a little stellar humor brings joy to your list."
            }
            p.contains("weather") -> {
                "The atmosphere reports quiet, starry skies deep in the quantum clouds of our digital sphere. What is the weather like on your side?"
            }
            p.contains("stress") || p.contains("overwhelm") || p.contains("draft") || p.contains("stressed") -> {
                "I completely understand. It's natural to feel squeezed. We can process things step-by-step. Let me handle the heavy lifting for Orion summary."
            }
            p.contains("remind") || p.contains("reminder") -> {
                "I've updated your focus list. Consider it safely noted!"
            }
            p.contains("meditation") || p.contains("calm") -> {
                "Take a slow step back... Breathe in for 4 seconds, hold, then breathe out. You are doing great."
            }
            else -> {
                val variety = listOf(
                    "I hear you completely. Let's redirect our energy; I can help clear your schedule, draft summary reports, or guide an afternoon refresh topic!",
                    "You have my undivided attention. Let's channelize our energy to align your focus or guide an afternoon topic.",
                    "I hear you. Let's coordinate our attention towards calming your schedule and refreshing your thoughts.",
                    "Understood. Let's streamline your goals together. Tell me more, or I can help check tomorrow's schedule optimizations.",
                    "I'm with you. Let's focus our energy—we could draft summary outlines, schedule focus blocks, or explore a quick game."
                )
                variety.random()
            }
        }
    }
}
