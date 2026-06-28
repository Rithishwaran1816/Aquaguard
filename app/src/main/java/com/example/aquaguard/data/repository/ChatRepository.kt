package com.example.aquaguard.data.repository

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.Content
import com.google.ai.client.generativeai.type.GenerateContentResponse
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getStreamingResponse(history: List<Content>, prompt: String): Flow<GenerateContentResponse>
}

class GeminiChatRepository : ChatRepository {
    // PLEASE REPLACE WITH YOUR GEMINI API KEY FROM https://aistudio.google.com/
    private val apiKey = ""
    
    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = apiKey
    )

    override fun getStreamingResponse(history: List<Content>, prompt: String): Flow<GenerateContentResponse> {
        val chat = generativeModel.startChat(history)
        return chat.sendMessageStream(prompt)
    }
}
