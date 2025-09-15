package com.example.loveos.domain.model

data class ChatUser(
    val id: String,
    val name: String,
    val profileImageUrl: String?,
    val isOnline: Boolean,
    val lastSeen: String,
    val lastMessage: String?,
    val lastMessageTime: String?,
    val unreadCount: Int = 0
)
