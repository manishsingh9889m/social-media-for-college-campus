package com.srgian.app.domain.repository

import com.srgian.app.domain.model.ChatMessage
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getMessages(peerId: String): Flow<Result<List<ChatMessage>>>
    fun sendMessage(receiverId: String, content: String): Flow<Result<Unit>>
}
