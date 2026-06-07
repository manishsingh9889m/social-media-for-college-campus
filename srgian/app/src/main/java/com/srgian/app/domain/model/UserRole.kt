package com.srgian.app.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class UserRole {
    STUDENT,
    TEACHER,
    AUTHORITY
}
