package com.srgian.app.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class StudyMaterial(
    val id: String,
    val uploaderId: String,
    val uploaderName: String,
    val title: String,
    val description: String?,
    val fileUrl: String,
    val subject: String,
    val type: String, // e.g., "PDF", "Notes", "Announcement"
    val createdAt: String
)
