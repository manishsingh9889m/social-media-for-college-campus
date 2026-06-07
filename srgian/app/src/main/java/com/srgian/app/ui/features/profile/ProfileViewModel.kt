package com.srgian.app.ui.features.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.srgian.app.domain.model.User
import com.srgian.app.domain.model.UserRole
import com.srgian.app.domain.repository.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<User?>(null)
    val uiState: StateFlow<User?> = _uiState.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _updateSuccess = MutableStateFlow<Boolean?>(null)
    val updateSuccess: StateFlow<Boolean?> = _updateSuccess.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadProfile()
    }

    fun loadProfile(userId: String = "user1") {
        viewModelScope.launch {
            _isLoading.value = true
            profileRepository.getProfile(userId).collect { result ->
                result.onSuccess { user ->
                    _uiState.value = user
                }.onFailure { error ->
                    _errorMessage.value = error.message
                    // Fallback to mock data if backend isn't ready just so UI doesn't crash completely during testing
                    if (_uiState.value == null) {
                        _uiState.value = User(
                            id = "user1", role = UserRole.STUDENT, name = "John Doe",
                            rollNumber = "CS21B1042", department = "Computer Science",
                            email = "john@srgian.edu", avatarUrl = "https://i.pravatar.cc/250?u=1",
                            bio = "Android enthusiast | Always learning", followersCount = 145, followingCount = 230
                        )
                    }
                }
                _isLoading.value = false
            }
        }
    }

    fun updateProfile(userId: String = "user1", name: String, bio: String, department: String, rollNumber: String, avatarFile: File?) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            profileRepository.updateProfile(userId, name, bio, department, rollNumber, avatarFile).collect { result ->
                result.onSuccess { newAvatarUrl ->
                    _updateSuccess.value = true
                    // Refresh data
                    loadProfile(userId)
                }.onFailure { e ->
                    _errorMessage.value = e.message ?: "Failed to update profile"
                }
                _isLoading.value = false
            }
        }
    }

    fun resetUpdateState() {
        _updateSuccess.value = null
        _errorMessage.value = null
    }
}
