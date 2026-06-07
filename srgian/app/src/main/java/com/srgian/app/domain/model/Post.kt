package com.srgian.app.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Post(
    val id: String,
    val userId: String,
    val content: String,
    val imageUrl: String? = null,
    val mediaType: String? = "image", // "image" or "video"
    val createdAt: String,
    val likesCount: Int = 0,
    val commentsCount: Int = 0,
    val userName: String? = null,
    val userAvatarUrl: String? = null,
    val userRole: UserRole? = null,
    val tags: List<String>? = null
)
