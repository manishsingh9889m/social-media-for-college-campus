package com.srgian.app.domain.repository

import com.srgian.app.domain.model.User
import kotlinx.coroutines.flow.Flow
import java.io.File

interface ProfileRepository {
    fun getProfile(userId: String): Flow<Result<User>>
    fun updateProfile(userId: String, name: String?, bio: String?, department: String?, rollNumber: String?, avatarFile: File?): Flow<Result<String?>> 
}
