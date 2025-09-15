package com.example.loveos.domain.model

data class User(
    val id: String = "",
    val name: String = "",
    val age: Int = 0,
    val gender: String = "",
    val orientation: String = "",
    val culturalBackground: String = "",
    val faithBackground: String = "",
    val relationshipIntentions: String = "",
    val profilePhotoUrl: String = "",
    val location: String = "",
    val isOnboardingComplete: Boolean = false,
    val quizResults: Map<String, Any> = emptyMap(),
    val createdAt: Long = System.currentTimeMillis()
)
