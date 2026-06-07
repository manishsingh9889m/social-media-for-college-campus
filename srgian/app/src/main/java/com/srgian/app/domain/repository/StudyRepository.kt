package com.srgian.app.domain.repository

import com.srgian.app.domain.model.StudyMaterial
import kotlinx.coroutines.flow.Flow

interface StudyRepository {
    fun getMaterials(subject: String? = null): Flow<Result<List<StudyMaterial>>>
    fun uploadMaterial(title: String, description: String?, subject: String, type: String, fileUri: String): Flow<Result<Unit>>
}
