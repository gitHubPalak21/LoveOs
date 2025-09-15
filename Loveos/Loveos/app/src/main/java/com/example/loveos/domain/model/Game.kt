package com.example.loveos.domain.model

data class Game(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val difficulty: String,
    val estimatedTime: String,
    val imageUrl: String?,
    val gameUrl: String
)
