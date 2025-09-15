package com.example.loveos.data.repository

import com.example.loveos.domain.model.AssistantMessage
import com.example.loveos.domain.model.BondingTip
import com.example.loveos.domain.model.Match
import com.example.loveos.domain.model.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContentRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : ContentRepositoryInterface {
    private val bondingTipsCollection = firestore.collection("bonding_tips")
    private val assistantMessagesCollection = firestore.collection("assistant_messages")
    private val matchesCollection = firestore.collection("matches")

    override suspend fun getBondingTips(): Flow<Result<List<BondingTip>>> = flow {
        emit(try {
            val snapshot = bondingTipsCollection.get().await()
            val tips = snapshot.toObjects(BondingTip::class.java)
            Result.success(tips)
        } catch (e: Exception) {
            Result.failure(e)
        })
    }

    override suspend fun getAssistantMessages(): Flow<Result<List<AssistantMessage>>> = flow {
        emit(try {
            val snapshot = assistantMessagesCollection.get().await()
            val messages = snapshot.toObjects(AssistantMessage::class.java)
            Result.success(messages)
        } catch (e: Exception) {
            Result.failure(e)
        })
    }

    suspend fun getPlaceholderMatches(userId: String): Flow<Result<List<Match>>> = flow {
        try {
            // For now, return placeholder matches - will be replaced with ML recommendations later
            val placeholderMatches = listOf(
                Match(
                    id = "match1",
                    userId = userId,
                    matchedUserId = "user1",
                    matchedUser = User(
                        id = "user1",
                        name = "Sarah",
                        age = 25,
                        gender = "Female",
                        location = "New York"
                    ),
                    compatibilityScore = 85
                ),
                Match(
                    id = "match2",
                    userId = userId,
                    matchedUserId = "user2",
                    matchedUser = User(
                        id = "user2",
                        name = "Emma",
                        age = 28,
                        gender = "Female",
                        location = "Los Angeles"
                    ),
                    compatibilityScore = 78
                ),
                Match(
                    id = "match3",
                    userId = userId,
                    matchedUserId = "user3",
                    matchedUser = User(
                        id = "user3",
                        name = "Jessica",
                        age = 26,
                        gender = "Female",
                        location = "Chicago"
                    ),
                    compatibilityScore = 72
                )
            )
            emit(Result.success(placeholderMatches))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
