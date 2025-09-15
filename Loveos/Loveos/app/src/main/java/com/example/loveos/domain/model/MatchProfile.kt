package com.example.loveos.domain.model

data class MatchProfile(
    val id: String,
    val name: String,
    val age: Int,
    val location: String,
    val profileImageUrl: String,
    val compatibilityScore: Int,
    val isOnline: Boolean = true
)
