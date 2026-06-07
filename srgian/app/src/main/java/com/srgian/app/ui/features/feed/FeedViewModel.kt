package com.srgian.app.ui.features.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.srgian.app.domain.model.Post
import com.srgian.app.domain.repository.FeedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val feedRepository: FeedRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<FeedUiState>(FeedUiState.Loading)
    val uiState: StateFlow<FeedUiState> = _uiState.asStateFlow()

    init {
        loadFeed()
    }

    fun loadFeed() {
        _uiState.value = FeedUiState.Loading
        viewModelScope.launch {
            feedRepository.getFeedPosts().collect { result ->
                if (result.isSuccess) {
                    _uiState.value = FeedUiState.Success(result.getOrDefault(emptyList()))
                } else {
                    _uiState.value = FeedUiState.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
                }
            }
        }
    }

    fun likePost(postId: String) {
        viewModelScope.launch {
            feedRepository.likePost(postId)
            // Ideally update UI eagerly here
            // loadFeed()
        }
    }
}

sealed class FeedUiState {
    object Loading : FeedUiState()
    data class Success(val posts: List<Post>) : FeedUiState()
    data class Error(val message: String) : FeedUiState()
}
