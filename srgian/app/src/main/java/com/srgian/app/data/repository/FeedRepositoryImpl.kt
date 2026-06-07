package com.srgian.app.data.repository

import com.srgian.app.domain.model.Post
import com.srgian.app.domain.model.TagUser
import com.srgian.app.domain.repository.FeedRepository
import com.srgian.app.core.Constants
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
data class PostsResponse(val success: Boolean, val data: List<Post>? = null, val message: String? = null)

@Serializable
data class SearchUsersResponse(val success: Boolean, val data: List<TagUser>? = null, val message: String? = null)

@Serializable
data class SimpleResponse(val success: Boolean, val message: String? = null)

class FeedRepositoryImpl @Inject constructor(
    private val httpClient: HttpClient
) : FeedRepository {

    override fun getFeedPosts(): Flow<Result<List<Post>>> = flow {
        try {
            val response: PostsResponse = httpClient.get("${Constants.BASE_URL}feed/get_posts.php").body()
            if (response.success && response.data != null) {
                emit(Result.success(response.data))
            } else {
                emit(Result.failure(Exception(response.message ?: "Failed to load posts")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun createPost(content: String, mediaFile: File?, taggedUserIds: List<String>): Flow<Result<Unit>> = flow {
        try {
            val response: SimpleResponse = httpClient.submitFormWithBinaryData(
                url = "${Constants.BASE_URL}feed/create_post.php",
                formData = formData {
                    append("userId", "user1") // TODO: get from authenticated session
                    append("content", content)
                    append("taggedUsers", taggedUserIds.joinToString(","))
                    
                    if (mediaFile != null) {
                        append("media", mediaFile.readBytes(), Headers.build {
                            append(HttpHeaders.ContentType, "application/octet-stream")
                            append(HttpHeaders.ContentDisposition, "filename=\"${mediaFile.name}\"")
                        })
                    }
                }
            ).body()

            if (response.success) {
                emit(Result.success(Unit))
            } else {
                emit(Result.failure(Exception(response.message ?: "Failed to create post")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun searchUsers(query: String): Flow<Result<List<TagUser>>> = flow {
        try {
            val response: SearchUsersResponse = httpClient.get("${Constants.BASE_URL}feed/search_users.php") {
                parameter("query", query)
            }.body()
            
            if (response.success && response.data != null) {
                emit(Result.success(response.data))
            } else {
                emit(Result.failure(Exception(response.message ?: "Search failed")))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun likePost(postId: String): Flow<Result<Unit>> = flow {
        emit(Result.success(Unit)) // Dummy for now
    }
}
