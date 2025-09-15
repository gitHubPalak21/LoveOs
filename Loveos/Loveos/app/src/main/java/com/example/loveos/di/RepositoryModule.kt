package com.example.loveos.di

import com.example.loveos.data.repository.OfflineDataRepository
import com.example.loveos.data.repository.QuizRepositoryInterface
import com.example.loveos.data.repository.ContentRepositoryInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class OfflineMode

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    @OfflineMode
    fun provideOfflineQuizRepository(
        offlineDataRepository: OfflineDataRepository
    ): QuizRepositoryInterface = offlineDataRepository

    @Provides
    @Singleton
    @OfflineMode
    fun provideOfflineContentRepository(
        offlineDataRepository: OfflineDataRepository
    ): ContentRepositoryInterface = offlineDataRepository
}
