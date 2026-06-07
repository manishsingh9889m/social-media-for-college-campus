package com.srgian.app.ui.features.feed

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.srgian.app.domain.model.TagUser
import com.srgian.app.domain.repository.FeedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject

@HiltViewModel
class CreatePostViewModel @Inject constructor(
    private val feedRepository: FeedRepository
) : ViewModel() {

    private val _postContent = MutableStateFlow("")
    val postContent: StateFlow<String> = _postContent.asStateFlow()

    private val _selectedMediaUri = MutableStateFlow<Uri?>(null)
    val selectedMediaUri: StateFlow<Uri?> = _selectedMediaUri.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<TagUser>>(emptyList())
    val searchResults: StateFlow<List<TagUser>> = _searchResults.asStateFlow()

    private val _taggedUsers = MutableStateFlow<List<TagUser>>(emptyList())
    val taggedUsers: StateFlow<List<TagUser>> = _taggedUsers.asStateFlow()

    private val _isUploading = MutableStateFlow(false)
    val isUploading: StateFlow<Boolean> = _isUploading.asStateFlow()

    private val _uploadSuccess = MutableStateFlow<Boolean?>(null)
    val uploadSuccess: StateFlow<Boolean?> = _uploadSuccess.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun updateContent(content: String) {
        _postContent.value = content
    }

    fun updateMedia(uri: Uri?) {
        _selectedMediaUri.value = uri
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        if (query.length >= 1) {
            searchUsers(query)
        } else {
            _searchResults.value = emptyList()
        }
    }

    private fun searchUsers(query: String) {
        viewModelScope.launch {
            feedRepository.searchUsers(query).collect { result ->
                result.onSuccess { users ->
                    // Exclude already tagged users
                    val currentTaggedIds = _taggedUsers.value.map { it.id }
                    _searchResults.value = users.filter { it.id !in currentTaggedIds }
                }.onFailure {
                    _searchResults.value = emptyList()
                }
            }
        }
    }

    fun addTag(user: TagUser) {
        if (_taggedUsers.value.none { it.id == user.id }) {
            _taggedUsers.value = _taggedUsers.value + user
        }
        _searchQuery.value = ""
        _searchResults.value = emptyList()
    }

    fun removeTag(user: TagUser) {
        _taggedUsers.value = _taggedUsers.value.filter { it.id != user.id }
    }

    fun createPost(context: Context) {
        viewModelScope.launch {
            _isUploading.value = true
            _errorMessage.value = null
            
            var mediaFile: File? = null
            _selectedMediaUri.value?.let { uri ->
                try {
                    val inputStream = context.contentResolver.openInputStream(uri)
                    // Create a temporary file to upload
                    val ext = context.contentResolver.getType(uri)?.substringAfterLast('/') ?: "jpg"
                    val tempFile = File.createTempFile("upload", ".$ext", context.cacheDir)
                    val outputStream = FileOutputStream(tempFile)
                    inputStream?.copyTo(outputStream)
                    inputStream?.close()
                    outputStream.close()
                    mediaFile = tempFile
                } catch (e: Exception) {
                    _errorMessage.value = "Failed to process media file: ${e.message}"
                    _isUploading.value = false
                    return@launch
                }
            }

            val taggedIds = _taggedUsers.value.map { it.id }
            
            feedRepository.createPost(_postContent.value, mediaFile, taggedIds)
                .collect { result ->
                    result.onSuccess {
                        _uploadSuccess.value = true
                    }.onFailure { e ->
                        _errorMessage.value = e.message ?: "Failed to upload post"
                    }
                    _isUploading.value = false
                    // Clean up temp file
                    mediaFile?.delete()
                }
        }
    }
    
    fun resetState() {
        _uploadSuccess.value = null
        _errorMessage.value = null
    }
}
