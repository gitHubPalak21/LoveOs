package com.example.loveos.ui.bonding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.domain.model.ChatUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BondingUiState(
    val chatUsers: List<ChatUser> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class BondingViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(BondingUiState())
    val uiState: StateFlow<BondingUiState> = _uiState.asStateFlow()

    fun loadChatUsers() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // Mock chat users - replace with actual repository call
                val users = listOf(
                    ChatUser(
                        id = "user1",
                        name = "Emma Johnson",
                        profileImageUrl = null,
                        isOnline = true,
                        lastSeen = "Online",
                        lastMessage = "Hey! How was your day today?",
                        lastMessageTime = "2:30 PM",
                        unreadCount = 3
                    ),
                    ChatUser(
                        id = "user2",
                        name = "Alex Chen",
                        profileImageUrl = null,
                        isOnline = false,
                        lastSeen = "Last seen 5 min ago",
                        lastMessage = "That sounds like a great plan!",
                        lastMessageTime = "1:45 PM",
                        unreadCount = 0
                    ),
                    ChatUser(
                        id = "user3",
                        name = "Sarah Williams",
                        profileImageUrl = null,
                        isOnline = true,
                        lastSeen = "Online",
                        lastMessage = "Can't wait to try that new game!",
                        lastMessageTime = "12:20 PM",
                        unreadCount = 1
                    ),
                    ChatUser(
                        id = "user4",
                        name = "Michael Davis",
                        profileImageUrl = null,
                        isOnline = false,
                        lastSeen = "Last seen 2 hours ago",
                        lastMessage = "Thanks for the recommendation 😊",
                        lastMessageTime = "11:15 AM",
                        unreadCount = 0
                    ),
                    ChatUser(
                        id = "user5",
                        name = "Lisa Rodriguez",
                        profileImageUrl = null,
                        isOnline = true,
                        lastSeen = "Online",
                        lastMessage = "Looking forward to our video call!",
                        lastMessageTime = "Yesterday",
                        unreadCount = 2
                    )
                )
                
                _uiState.value = _uiState.value.copy(
                    chatUsers = users,
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load chat users: ${e.message}"
                )
            }
        }
    }
}
