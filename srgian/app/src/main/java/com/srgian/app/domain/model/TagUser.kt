package com.srgian.app.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class TagUser(
    val id: String,
    val name: String,
    val role: String,
    val avatarUrl: String? = null
)
