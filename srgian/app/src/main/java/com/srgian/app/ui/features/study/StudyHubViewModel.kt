package com.srgian.app.ui.features.study

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.srgian.app.domain.model.StudyMaterial
import com.srgian.app.domain.repository.StudyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StudyHubViewModel @Inject constructor(
    private val studyRepository: StudyRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<StudyUiState>(StudyUiState.Loading)
    val uiState: StateFlow<StudyUiState> = _uiState.asStateFlow()

    init {
        loadMaterials()
    }

    fun loadMaterials(subject: String? = null) {
        _uiState.value = StudyUiState.Loading
        viewModelScope.launch {
            studyRepository.getMaterials(subject).collect { result ->
                if (result.isSuccess) {
                    _uiState.value = StudyUiState.Success(result.getOrDefault(emptyList()))
                } else {
                    _uiState.value = StudyUiState.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
                }
            }
        }
    }
}

sealed class StudyUiState {
    object Loading : StudyUiState()
    data class Success(val materials: List<StudyMaterial>) : StudyUiState()
    data class Error(val message: String) : StudyUiState()
}
