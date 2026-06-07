package com.srgian.app.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class ChatMessage(
    val id: String,
    val senderId: String,
    val receiverId: String,
    val content: String,
    val isRead: Boolean,
    val createdAt: String,
    val isMine: Boolean
)
