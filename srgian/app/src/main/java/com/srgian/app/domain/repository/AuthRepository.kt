package com.srgian.app.domain.repository

import com.srgian.app.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun verifyStudentInDirectory(idNumber: String, email: String): Flow<Result<Boolean>>
    fun signUpWithEmailAndPassword(email: String, password: String, role: UserRole, additionalData: Map<String, Any>): Flow<Result<Unit>>
    fun loginWithEmailAndPassword(email: String, password: String): Flow<Result<Unit>>
    suspend fun isUserLoggedIn(): Boolean
    suspend fun logOut()
}
