package com.srgian.app.data.repository

import com.srgian.app.domain.model.UserRole
import com.srgian.app.domain.repository.AuthRepository
import com.srgian.app.core.Constants
import com.srgian.app.core.SessionManager
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable
import javax.inject.Inject

@Serializable
data class VerifyRequest(val id_number: String, val email: String)

@Serializable
data class RegisterRequest(
    val email: String, 
    val password: String, 
    val role: String, 
    val name: String,
    val id_number: String? = null,
    val department: String? = null
)

@Serializable
data class LoginRequest(val email: String, val password: String)

@Serializable
data class ApiResponse(val success: Boolean, val message: String? = null)

class AuthRepositoryImpl @Inject constructor(
    private val httpClient: HttpClient,
    private val sessionManager: SessionManager
) : AuthRepository {

    override fun verifyStudentInDirectory(idNumber: String, email: String): Flow<Result<Boolean>> = flow {
        try {
            val response: ApiResponse = httpClient.post("${Constants.BASE_URL}auth/verify_user.php") {
                setBody(VerifyRequest(idNumber, email))
            }.body()

            if (response.success) {
                emit(Result.success(true))
            } else {
                emit(Result.failure(Exception(response.message ?: "User not authorized by college. Credentials mismatch.")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun signUpWithEmailAndPassword(
        email: String,
        password: String,
        role: UserRole,
        additionalData: Map<String, Any>
    ): Flow<Result<Unit>> = flow {
        try {
            val name = additionalData["name"]?.toString() ?: "Unknown"
            val idNumber = additionalData["id_number"]?.toString()
            val department = additionalData["department"]?.toString()
            
            val response: ApiResponse = httpClient.post("${Constants.BASE_URL}auth/register.php") {
                setBody(RegisterRequest(email, password, role.name, name, idNumber, department))
            }.body()
            
            if (response.success) {
                sessionManager.setLoggedIn(true)
                emit(Result.success(Unit))
            } else {
                emit(Result.failure(Exception(response.message ?: "Registration failed")))
            }

        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun loginWithEmailAndPassword(email: String, password: String): Flow<Result<Unit>> = flow {
        try {
            val response: ApiResponse = httpClient.post("${Constants.BASE_URL}auth/login.php") {
                setBody(LoginRequest(email, password))
            }.body()
            
            if (response.success) {
                sessionManager.setLoggedIn(true)
                emit(Result.success(Unit))
            } else {
                emit(Result.failure(Exception(response.message ?: "Invalid credentials.")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override suspend fun isUserLoggedIn(): Boolean {
        return sessionManager.isLoggedIn.value
    }
    
    override suspend fun logOut() {
        sessionManager.setLoggedIn(false)
    }
}
