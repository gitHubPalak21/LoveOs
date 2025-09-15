package com.example.loveos.ui.bonding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.domain.model.ChatMessage
import com.example.loveos.domain.model.MessageType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()
    
    fun loadMessages(userId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // Mock messages - replace with actual repository call
                val messages = generateSampleMessages(userId)
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    messages = messages,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load messages: ${e.message}"
                )
            }
        }
    }
    
    fun sendMessage(receiverId: String, message: String) {
        viewModelScope.launch {
            try {
                val newMessage = ChatMessage(
                    id = System.currentTimeMillis().toString(),
                    senderId = "current_user",
                    receiverId = receiverId,
                    message = message,
                    timestamp = System.currentTimeMillis(),
                    isRead = false,
                    messageType = MessageType.TEXT
                )
                
                val currentMessages = _uiState.value.messages.toMutableList()
                currentMessages.add(newMessage)
                
                _uiState.value = _uiState.value.copy(messages = currentMessages)
                
                // Simulate receiving a response after a delay
                kotlinx.coroutines.delay(2000)
                val responseMessage = ChatMessage(
                    id = (System.currentTimeMillis() + 1).toString(),
                    senderId = receiverId,
                    receiverId = "current_user",
                    message = generateAutoResponse(message),
                    timestamp = System.currentTimeMillis(),
                    isRead = false,
                    messageType = MessageType.TEXT
                )
                
                val updatedMessages = _uiState.value.messages.toMutableList()
                updatedMessages.add(responseMessage)
                _uiState.value = _uiState.value.copy(messages = updatedMessages)
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to send message: ${e.message}"
                )
            }
        }
    }
    
    private fun generateSampleMessages(userId: String): List<ChatMessage> {
        val currentTime = System.currentTimeMillis()
        return listOf(
            ChatMessage(
                id = "1",
                senderId = userId,
                receiverId = "current_user",
                message = "Hey! How are you doing today?",
                timestamp = currentTime - 3600000, // 1 hour ago
                isRead = true
            ),
            ChatMessage(
                id = "2",
                senderId = "current_user",
                receiverId = userId,
                message = "Hi! I'm doing great, thanks for asking! How about you?",
                timestamp = currentTime - 3500000,
                isRead = true
            ),
            ChatMessage(
                id = "3",
                senderId = userId,
                receiverId = "current_user",
                message = "I'm wonderful! Just finished a great workout. Want to play a game together later?",
                timestamp = currentTime - 3400000,
                isRead = true
            ),
            ChatMessage(
                id = "4",
                senderId = "current_user",
                receiverId = userId,
                message = "That sounds amazing! I'd love to. What game did you have in mind?",
                timestamp = currentTime - 3300000,
                isRead = true
            )
        )
    }
    
    private fun generateAutoResponse(message: String): String {
        val responses = listOf(
            "That's interesting! Tell me more about it.",
            "I completely agree with you on that!",
            "Haha, that's so funny! 😄",
            "Thanks for sharing that with me.",
            "That sounds really cool!",
            "I'd love to hear more about your thoughts on this.",
            "You always have such great insights!",
            "That's exactly what I was thinking too!"
        )
        return responses.random()
    }
}

data class ChatUiState(
    val isLoading: Boolean = false,
    val messages: List<ChatMessage> = emptyList(),
    val errorMessage: String? = null
)
