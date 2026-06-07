package com.srgian.app.domain.repository

import com.srgian.app.domain.model.Post
import com.srgian.app.domain.model.TagUser
import kotlinx.coroutines.flow.Flow
import java.io.File

interface FeedRepository {
    fun getFeedPosts(): Flow<Result<List<Post>>>
    fun createPost(content: String, mediaFile: File?, taggedUserIds: List<String>): Flow<Result<Unit>>
    fun likePost(postId: String): Flow<Result<Unit>>
    fun searchUsers(query: String): Flow<Result<List<TagUser>>>
}
