package com.example.loveos.data.repository

import com.example.loveos.domain.model.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val usersCollection = firestore.collection("users")

    suspend fun saveUser(user: User): Flow<Result<Unit>> = flow {
        try {
            usersCollection.document(user.id).set(user).await()
            emit(Result.success(Unit))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    suspend fun getUserProfile(userId: String): User? {
        return try {
            val document = usersCollection.document(userId).get().await()
            document.toObject(User::class.java)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getUser(userId: String): Flow<Result<User?>> = flow {
        try {
            val document = usersCollection.document(userId).get().await()
            val user = document.toObject(User::class.java)
            emit(Result.success(user))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    suspend fun updateUser(userId: String, updates: Map<String, Any>): Flow<Result<Unit>> = flow {
        try {
            usersCollection.document(userId).update(updates).await()
            emit(Result.success(Unit))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
