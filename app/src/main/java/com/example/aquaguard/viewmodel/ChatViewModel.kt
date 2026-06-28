package com.example.aquaguard.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aquaguard.data.model.ChatUIModel
import com.example.aquaguard.data.repository.ChatRepository
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

sealed class ChatState {
    object Idle : ChatState()
    object Loading : ChatState()
    data class Error(val message: String) : ChatState()
}

class ChatViewModel(
    private val chatRepository: ChatRepository
) : ViewModel() {
    
    private val _messages = mutableStateListOf<ChatUIModel>(
        ChatUIModel("Hello! I am AquaAI. I've switched to real-time streaming to assist you better. How can I help?", false)
    )
    val messages: List<ChatUIModel> = _messages

    private val _state = MutableStateFlow<ChatState>(ChatState.Idle)
    val state: StateFlow<ChatState> = _state

    fun sendMessage(text: String) {
        if (text.isBlank()) return

        // 1. Add user message
        _messages.add(ChatUIModel(text, true))
        _state.value = ChatState.Loading

        // 2. Prepare context for Gemini
        val history = _messages.dropLast(1).map { msg ->
            content(role = if (msg.isUser) "user" else "model") { text(msg.text) }
        }

        // 3. Create a placeholder for AI response that we will update in real-time
        val aiMessageIndex = _messages.size
        _messages.add(ChatUIModel("", false))

        viewModelScope.launch {
            var fullResponse = ""
            
            chatRepository.getStreamingResponse(history, text)
                .catch { e ->
                    _messages.removeAt(aiMessageIndex)
                    _state.value = ChatState.Error(e.message ?: "Failed to connect to AI")
                }
                .collect { response ->
                    _state.value = ChatState.Idle // Once we get the first chunk, it's not "loading" anymore
                    val chunk = response.text ?: ""
                    fullResponse += chunk
                    
                    // Update the last message in the list with the new accumulated text
                    _messages[aiMessageIndex] = _messages[aiMessageIndex].copy(text = fullResponse)
                }
        }
    }

    fun clearError() {
        _state.value = ChatState.Idle
    }
}
