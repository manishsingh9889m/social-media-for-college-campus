package com.srgian.app.ui.features.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.srgian.app.domain.model.ChatMessage
import com.srgian.app.domain.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState.Loading)
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init {
        loadMessages("peer1") // Default mock peer
    }

    fun loadMessages(peerId: String) {
        viewModelScope.launch {
            chatRepository.getMessages(peerId).collect { result ->
                if (result.isSuccess) {
                    _uiState.value = ChatUiState.Success(result.getOrDefault(emptyList()))
                } else {
                    _uiState.value = ChatUiState.Error(result.exceptionOrNull()?.message ?: "Error loading messages")
                }
            }
        }
    }

    fun sendMessage(receiverId: String, content: String) {
        viewModelScope.launch {
            chatRepository.sendMessage(receiverId, content)
            // Re-fetch to simulate update
            loadMessages(receiverId)
        }
    }
}

sealed class ChatUiState {
    object Loading : ChatUiState()
    data class Success(val messages: List<ChatMessage>) : ChatUiState()
    data class Error(val message: String) : ChatUiState()
}
