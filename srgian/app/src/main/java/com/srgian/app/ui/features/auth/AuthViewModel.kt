package com.srgian.app.ui.features.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.srgian.app.domain.model.UserRole
import com.srgian.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    fun verifyAndSignupStudent(
        rollNumber: String, 
        email: String, 
        password: String, 
        name: String, 
        dob: String
    ) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            authRepository.verifyStudentInDirectory(idNumber = rollNumber, email = email).collect { verificationResult ->
                if (verificationResult.isSuccess) {
                    val additionalData = mapOf(
                        "name" to name,
                        "id_number" to rollNumber,
                        "dob" to dob,
                        "email" to email
                    )
                    authRepository.signUpWithEmailAndPassword(
                        email = email,
                        password = password,
                        role = UserRole.STUDENT,
                        additionalData = additionalData
                    ).collect { signupResult ->
                        if (signupResult.isSuccess) {
                            _authState.value = AuthState.Success
                        } else {
                            _authState.value = AuthState.Error(signupResult.exceptionOrNull()?.message ?: "Signup Failed")
                        }
                    }
                } else {
                    _authState.value = AuthState.Error(verificationResult.exceptionOrNull()?.message ?: "Verification Failed")
                }
            }
        }
    }

    fun verifyAndSignupTeacher(
        idNumber: String,
        email: String,
        password: String,
        name: String,
        department: String
    ) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            authRepository.verifyStudentInDirectory(idNumber = idNumber, email = email).collect { verificationResult ->
                if (verificationResult.isSuccess) {
                    val additionalData = mapOf(
                        "name" to name,
                        "id_number" to idNumber,
                        "department" to department,
                        "email" to email
                    )
                    authRepository.signUpWithEmailAndPassword(
                        email = email,
                        password = password,
                        role = UserRole.TEACHER,
                        additionalData = additionalData
                    ).collect { signupResult ->
                        if (signupResult.isSuccess) {
                            _authState.value = AuthState.Success
                        } else {
                            _authState.value = AuthState.Error(signupResult.exceptionOrNull()?.message ?: "Signup Failed")
                        }
                    }
                } else {
                    _authState.value = AuthState.Error(verificationResult.exceptionOrNull()?.message ?: "Verification Failed")
                }
            }
        }
    }

    fun verifyAndSignupAuthority(
        idNumber: String,
        email: String,
        password: String,
        name: String
    ) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            authRepository.verifyStudentInDirectory(idNumber = idNumber, email = email).collect { verificationResult ->
                if (verificationResult.isSuccess) {
                    val additionalData = mapOf(
                        "name" to name,
                        "id_number" to idNumber,
                        "email" to email
                    )
                    authRepository.signUpWithEmailAndPassword(
                        email = email,
                        password = password,
                        role = UserRole.AUTHORITY,
                        additionalData = additionalData
                    ).collect { signupResult ->
                        if (signupResult.isSuccess) {
                            _authState.value = AuthState.Success
                        } else {
                            _authState.value = AuthState.Error(signupResult.exceptionOrNull()?.message ?: "Signup Failed")
                        }
                    }
                } else {
                    _authState.value = AuthState.Error(verificationResult.exceptionOrNull()?.message ?: "Verification Failed")
                }
            }
        }
    }

    fun login(email: String, password: String) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            authRepository.loginWithEmailAndPassword(email, password).collect { result ->
                if (result.isSuccess) {
                    _authState.value = AuthState.Success
                } else {
                    _authState.value = AuthState.Error(result.exceptionOrNull()?.message ?: "Login Failed")
                }
            }
        }
    }

    fun resetState() {
        _authState.value = AuthState.Initial
    }
}

sealed class AuthState {
    object Initial : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}
