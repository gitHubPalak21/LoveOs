package com.example.loveos.ui.assistant

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.data.repository.ContentRepositoryInterface
import com.example.loveos.di.OfflineMode
import com.example.loveos.domain.model.ChatMessage
import com.example.loveos.domain.model.MessageType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class AssistantUiState(
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class AssistantViewModel @Inject constructor(
    @OfflineMode private val contentRepository: ContentRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(AssistantUiState())
    val uiState: StateFlow<AssistantUiState> = _uiState.asStateFlow()

    private val currentUserId = "current_user"
    private val assistantId = "assistant_bot"

    init {
        loadMessages()
    }

    fun loadMessages() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            // Start with a friendly greeting from the assistant
            val initial = listOf(
                ChatMessage(
                    id = UUID.randomUUID().toString(),
                    senderId = assistantId,
                    receiverId = currentUserId,
                    message = "Hi! I’m your LoveOS assistant. Ask me anything about profiles, matching, dating tips, or safety.",
                    timestamp = System.currentTimeMillis(),
                    messageType = MessageType.TEXT
                )
            )
            _uiState.value = _uiState.value.copy(messages = initial, isLoading = false)
        }
    }

    fun sendMessage(userText: String) {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            // Append user's message
            val userMsg = ChatMessage(
                id = UUID.randomUUID().toString(),
                senderId = currentUserId,
                receiverId = assistantId,
                message = userText,
                timestamp = now,
                messageType = MessageType.TEXT
            )
            val updated = _uiState.value.messages + userMsg
            _uiState.value = _uiState.value.copy(messages = updated, isLoading = true, errorMessage = null)

            // Simulate thinking delay
            delay(350)

            // Find a helpful canned answer from repository based on keywords
            val botReplyText = runCatching {
                contentRepository.getAssistantMessages().first().getOrNull()
            }.getOrNull()
                ?.let { list ->
                    val lower = userText.lowercase()

                    // 1) Try direct keyword match against question/answer text
                    val direct = list.firstOrNull { msg ->
                        val q = msg.question.lowercase()
                        val a = msg.answer.lowercase()
                        // direct contains
                        if (q.contains(lower) || a.contains(lower)) {
                            true
                        } else {
                            val keywords = listOf(
                                "fight", "argu", "apolog", "jealous", "trust", "distance",
                                "spark", "exclusive", "green flag", "red flag", "money", "budget", "finance",
                                "chores", "boundary", "boundar", "future", "plans", "marriage", "kids",
                                "listen", "second date", "text", "reply"
                            )
                            keywords.any { kw ->
                                lower.contains(kw) && (q.contains(kw) || a.contains(kw) || msg.category.contains(kw, true))
                            }
                        }
                    }

                    // 2) Fallback to category mapping by keyword
                    val mapped = if (direct == null) {
                        val categoryByKeyword = mapOf(
                            "fight" to "Conflict Resolution",
                            "argu" to "Conflict Resolution",
                            "apolog" to "Communication",
                            "jealous" to "Emotional Health",
                            "trust" to "Trust",
                            "distance" to "Long Distance",
                            "spark" to "Connection",
                            "exclusive" to "Relationship Advice",
                            "green flag" to "Safety",
                            "red flag" to "Safety",
                            "money" to "Practical",
                            "budget" to "Practical",
                            "finance" to "Practical",
                            "chores" to "Practical",
                            "boundar" to "Boundaries",
                            "future" to "Planning",
                            "plans" to "Planning",
                            "marriage" to "Planning",
                            "kids" to "Planning",
                            "listen" to "Communication",
                            "second date" to "Dating Tips",
                            "text" to "Communication",
                            "reply" to "Communication",
                            "match" to "Matching",
                            "profile" to "Profile",
                            "date" to "Dating"
                        )
                        val targetCategory = categoryByKeyword.entries.firstOrNull { lower.contains(it.key) }?.value
                        targetCategory?.let { cat -> list.firstOrNull { it.category.equals(cat, true) } }
                    } else null

                    (direct ?: mapped)?.answer
                        ?: list.firstOrNull { it.isFrequent }?.answer
                }
                ?: "I’m here to help! Could you clarify your question? You can ask about conflicts, apologies, trust, long distance, keeping the spark, boundaries, planning, and more."

            val botMsg = ChatMessage(
                id = UUID.randomUUID().toString(),
                senderId = assistantId,
                receiverId = currentUserId,
                message = botReplyText,
                timestamp = System.currentTimeMillis(),
                messageType = MessageType.TEXT
            )

            _uiState.value = _uiState.value.copy(
                messages = _uiState.value.messages + botMsg,
                isLoading = false
            )
        }
    }
}
