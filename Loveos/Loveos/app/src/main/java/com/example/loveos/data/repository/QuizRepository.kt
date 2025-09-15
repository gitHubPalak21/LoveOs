package com.example.loveos.data.repository

import com.example.loveos.domain.model.Quiz
import com.example.loveos.domain.model.QuizResult
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuizRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : QuizRepositoryInterface {
    private val quizzesCollection = firestore.collection("quizzes")
    private val quizResultsCollection = firestore.collection("quiz_results")

    override suspend fun getQuizzes(): Flow<Result<List<Quiz>>> = flow {
        emit(try {
            val snapshot = quizzesCollection.get().await()
            val quizzes = snapshot.toObjects(Quiz::class.java)
            Result.success(quizzes)
        } catch (e: Exception) {
            Result.failure(e)
        })
    }

    override suspend fun saveQuizResult(quizResult: QuizResult): Flow<Result<Unit>> = flow {
        emit(try {
            quizResultsCollection.add(quizResult).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        })
    }

    override suspend fun getUserQuizResults(userId: String): Flow<Result<List<QuizResult>>> = flow {
        emit(try {
            val snapshot = quizResultsCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()
            val results = snapshot.toObjects(QuizResult::class.java)
            Result.success(results)
        } catch (e: Exception) {
            Result.failure(e)
        })
    }
}
