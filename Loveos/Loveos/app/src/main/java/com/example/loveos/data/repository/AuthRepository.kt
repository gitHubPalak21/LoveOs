package com.example.loveos.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {
    val currentUser: FirebaseUser?
        get() = firebaseAuth.currentUser

    fun isUserLoggedIn(): Boolean = currentUser != null

    suspend fun signInAnonymously(): Flow<Result<FirebaseUser>> = flow {
        try {
            val result = firebaseAuth.signInAnonymously().await()
            result.user?.let { user ->
                emit(Result.success(user))
            } ?: emit(Result.failure(Exception("Failed to sign in anonymously")))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    suspend fun signOut() {
        firebaseAuth.signOut()
    }
}
