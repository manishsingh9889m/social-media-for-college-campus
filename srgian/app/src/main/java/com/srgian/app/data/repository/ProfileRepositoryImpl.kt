package com.srgian.app.data.repository

import com.srgian.app.core.Constants
import com.srgian.app.domain.model.User
import com.srgian.app.domain.repository.ProfileRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable
import java.io.File
import javax.inject.Inject

@Serializable
data class ProfileResponse(val success: Boolean, val data: User? = null, val message: String? = null)

@Serializable
data class ProfileUpdateResponse(val success: Boolean, val avatarUrl: String? = null, val message: String? = null)

class ProfileRepositoryImpl @Inject constructor(
    private val httpClient: HttpClient
) : ProfileRepository {

    override fun getProfile(userId: String): Flow<Result<User>> = flow {
        try {
            val response: ProfileResponse = httpClient.get("${Constants.BASE_URL}profile/get_profile.php") {
                parameter("userId", userId)
            }.body()
            
            if (response.success && response.data != null) {
                emit(Result.success(response.data))
            } else {
                emit(Result.failure(Exception(response.message ?: "Failed to load profile")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun updateProfile(
        userId: String,
        name: String?,
        bio: String?,
        department: String?,
        rollNumber: String?,
        avatarFile: File?
    ): Flow<Result<String?>> = flow {
        try {
            val response: ProfileUpdateResponse = httpClient.submitFormWithBinaryData(
                url = "${Constants.BASE_URL}profile/update_profile.php",
                formData = formData {
                    append("userId", userId)
                    name?.let { append("name", it) }
                    bio?.let { append("bio", it) }
                    department?.let { append("department", it) }
                    rollNumber?.let { append("rollNumber", it) }
                    
                    if (avatarFile != null) {
                        append("avatar", avatarFile.readBytes(), Headers.build {
                            append(HttpHeaders.ContentType, "image/${avatarFile.extension}")
                            append(HttpHeaders.ContentDisposition, "filename=\"${avatarFile.name}\"")
                        })
                    }
                }
            ).body()

            if (response.success) {
                emit(Result.success(response.avatarUrl))
            } else {
                emit(Result.failure(Exception(response.message ?: "Failed to update profile")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
