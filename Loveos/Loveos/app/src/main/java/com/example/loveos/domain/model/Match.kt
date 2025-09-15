package com.example.loveos.domain.model

data class Match(
    val id: String = "",
    val userId: String = "",
    val matchedUserId: String = "",
    val matchedUser: User? = null,
    val compatibilityScore: Int = 0,
    val matchedAt: Long = System.currentTimeMillis(),
    val status: MatchStatus = MatchStatus.PENDING
)

enum class MatchStatus {
    PENDING,
    ACCEPTED,
    DECLINED,
    BLOCKED
}

data class BondingTip(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val category: String = "",
    val tags: List<String> = emptyList()
)

data class AssistantMessage(
    val id: String = "",
    val question: String = "",
    val answer: String = "",
    val category: String = "",
    val isFrequent: Boolean = false
)
