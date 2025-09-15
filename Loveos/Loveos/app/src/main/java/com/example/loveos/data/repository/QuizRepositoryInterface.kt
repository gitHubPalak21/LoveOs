package com.example.loveos.data.repository

import com.example.loveos.domain.model.Quiz
import com.example.loveos.domain.model.QuizResult
import kotlinx.coroutines.flow.Flow

interface QuizRepositoryInterface {
    suspend fun getQuizzes(): Flow<Result<List<Quiz>>>
    suspend fun saveQuizResult(quizResult: QuizResult): Flow<Result<Unit>>
    suspend fun getUserQuizResults(userId: String): Flow<Result<List<QuizResult>>>
}
