package com.example.aquaguard.data.model

data class ChatUIModel(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

// Internal API models for mapping if needed
data class ChatMessage(
    val role: String,
    val content: String
)
