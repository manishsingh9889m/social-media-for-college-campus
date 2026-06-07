package com.srgian.app.data.repository

import com.srgian.app.domain.model.StudyMaterial
import com.srgian.app.domain.repository.StudyRepository
import com.srgian.app.core.Constants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable
import javax.inject.Inject

@Serializable
data class MaterialsResponse(val success: Boolean, val data: List<StudyMaterial>? = null, val message: String? = null)

class StudyRepositoryImpl @Inject constructor(
    private val httpClient: HttpClient
) : StudyRepository {

    override fun getMaterials(subject: String?): Flow<Result<List<StudyMaterial>>> = flow {
        try {
            val response: MaterialsResponse = httpClient.get("${Constants.BASE_URL}study/get_materials.php") {
                parameter("subject", subject)
            }.body()
            
            if (response.success && response.data != null) {
                emit(Result.success(response.data))
            } else {
                emit(Result.failure(Exception(response.message ?: "Failed to load study materials")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun uploadMaterial(title: String, description: String?, subject: String, type: String, fileUri: String): Flow<Result<Unit>> = flow {
        emit(Result.success(Unit))
    }
}
