package com.srgian.app.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val role: UserRole,
    val name: String,
    val rollNumber: String? = null,
    val dob: String? = null,
    val email: String,
    val avatarUrl: String? = null,
    val bio: String? = null,
    val department: String? = null,
    val followersCount: Int = 0,
    val followingCount: Int = 0
)
