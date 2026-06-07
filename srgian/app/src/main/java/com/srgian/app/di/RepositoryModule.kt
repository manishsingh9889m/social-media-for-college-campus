package com.srgian.app.di

import com.srgian.app.data.repository.AuthRepositoryImpl
import com.srgian.app.data.repository.ChatRepositoryImpl
import com.srgian.app.data.repository.FeedRepositoryImpl
import com.srgian.app.data.repository.ProfileRepositoryImpl
import com.srgian.app.data.repository.StudyRepositoryImpl
import com.srgian.app.domain.repository.AuthRepository
import com.srgian.app.domain.repository.ChatRepository
import com.srgian.app.domain.repository.FeedRepository
import com.srgian.app.domain.repository.ProfileRepository
import com.srgian.app.domain.repository.StudyRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindFeedRepository(
        feedRepositoryImpl: FeedRepositoryImpl
    ): FeedRepository

    @Binds
    @Singleton
    abstract fun bindStudyRepository(
        studyRepositoryImpl: StudyRepositoryImpl
    ): StudyRepository
    
    @Binds
    @Singleton
    abstract fun bindChatRepository(
        chatRepositoryImpl: ChatRepositoryImpl
    ): ChatRepository

    @Binds
    @Singleton
    abstract fun bindProfileRepository(
        profileRepositoryImpl: ProfileRepositoryImpl
    ): ProfileRepository
}
