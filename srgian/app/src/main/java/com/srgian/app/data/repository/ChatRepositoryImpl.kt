package com.srgian.app.data.repository

import com.srgian.app.domain.model.ChatMessage
import com.srgian.app.domain.repository.ChatRepository
import com.srgian.app.core.Constants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable
import javax.inject.Inject

@Serializable
data class MessagesResponse(val success: Boolean, val data: List<ChatMessage>? = null, val message: String? = null)

class ChatRepositoryImpl @Inject constructor(
    private val httpClient: HttpClient
) : ChatRepository {

    override fun getMessages(peerId: String): Flow<Result<List<ChatMessage>>> = flow {
        try {
            val response: MessagesResponse = httpClient.get("${Constants.BASE_URL}chat/get_messages.php") {
                parameter("peerId", peerId)
            }.body()
            
            if (response.success && response.data != null) {
                emit(Result.success(response.data))
            } else {
                emit(Result.failure(Exception(response.message ?: "Failed to load chat messages")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun sendMessage(receiverId: String, content: String): Flow<Result<Unit>> = flow {
        emit(Result.success(Unit))
    }
}
