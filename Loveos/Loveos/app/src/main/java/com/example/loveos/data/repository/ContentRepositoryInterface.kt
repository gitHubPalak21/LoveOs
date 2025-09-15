package com.example.loveos.data.repository

import com.example.loveos.domain.model.AssistantMessage
import com.example.loveos.domain.model.BondingTip
import kotlinx.coroutines.flow.Flow

interface ContentRepositoryInterface {
    suspend fun getBondingTips(): Flow<Result<List<BondingTip>>>
    suspend fun getAssistantMessages(): Flow<Result<List<AssistantMessage>>>
}
