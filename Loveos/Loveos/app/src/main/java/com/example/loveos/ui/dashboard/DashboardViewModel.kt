package com.example.loveos.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.data.repository.AuthRepository
import com.example.loveos.data.repository.ContentRepository
import com.example.loveos.data.repository.QuizRepository
import com.example.loveos.data.repository.UserRepository
import com.example.loveos.domain.model.Match
import com.example.loveos.domain.model.MatchProfile
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardUiState(
    val userName: String = "User",
    val onboardingProgress: Float = 1.0f,
    val quizProgress: Float = 0.0f,
    val recommendedMatches: List<Match> = emptyList(),
    val matchProfiles: List<MatchProfile> = emptyList(),
    val filteredProfiles: List<MatchProfile> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val quizRepository: QuizRepository,
    private val contentRepository: ContentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            // Load match profiles immediately
            loadMatchProfiles()
            
            val currentUser = authRepository.currentUser
            if (currentUser != null) {
                // Load user data
                try {
                    val user = userRepository.getUserProfile(currentUser.uid)
                    _uiState.value = _uiState.value.copy(
                        userName = user?.name ?: "User"
                    )
                } catch (e: Exception) {
                    // Handle silently
                }

                // Load quiz progress
                quizRepository.getUserQuizResults(currentUser.uid).first().fold(
                    onSuccess = { results ->
                        quizRepository.getQuizzes().first().fold(
                            onSuccess = { allQuizzes ->
                                val progress = if (allQuizzes.isNotEmpty()) {
                                    results.size.toFloat() / allQuizzes.size.toFloat()
                                } else 0f
                                _uiState.value = _uiState.value.copy(quizProgress = progress)
                            },
                            onFailure = { /* Handle silently */ }
                        )
                    },
                    onFailure = { /* Handle silently */ }
                )

                // Load placeholder matches
                contentRepository.getPlaceholderMatches(currentUser.uid).first().fold(
                    onSuccess = { matches ->
                        _uiState.value = _uiState.value.copy(
                            recommendedMatches = matches,
                            isLoading = false
                        )
                    },
                    onFailure = { error ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = "Failed to load matches: ${error.message}"
                        )
                    }
                )
            } else {
                // Even without user, show profiles
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    private fun loadMatchProfiles() {
        val profiles = listOf(
            MatchProfile(
                id = "1",
                name = "Sophia",
                age = 28,
                location = "NYC",
                profileImageUrl = "https://randomuser.me/api/portraits/women/1.jpg",
                compatibilityScore = 94,
                isOnline = true
            ),
            MatchProfile(
                id = "2",
                name = "Ethan",
                age = 30,
                location = "NYC",
                profileImageUrl = "https://randomuser.me/api/portraits/men/2.jpg",
                compatibilityScore = 89,
                isOnline = true
            ),
            MatchProfile(
                id = "3",
                name = "Maya",
                age = 26,
                location = "LA",
                profileImageUrl = "https://randomuser.me/api/portraits/women/3.jpg",
                compatibilityScore = 92,
                isOnline = false
            ),
            MatchProfile(
                id = "4",
                name = "Alex",
                age = 32,
                location = "SF",
                profileImageUrl = "https://randomuser.me/api/portraits/men/4.jpg",
                compatibilityScore = 87,
                isOnline = true
            ),
            MatchProfile(
                id = "5",
                name = "Emma",
                age = 29,
                location = "Chicago",
                profileImageUrl = "https://randomuser.me/api/portraits/women/5.jpg",
                compatibilityScore = 91,
                isOnline = true
            ),
            MatchProfile(
                id = "6",
                name = "Ryan",
                age = 31,
                location = "Boston",
                profileImageUrl = "https://randomuser.me/api/portraits/men/6.jpg",
                compatibilityScore = 85,
                isOnline = false
            ),
            MatchProfile(
                id = "7",
                name = "Zoe",
                age = 27,
                location = "Seattle",
                profileImageUrl = "https://randomuser.me/api/portraits/women/7.jpg",
                compatibilityScore = 93,
                isOnline = true
            ),
            MatchProfile(
                id = "8",
                name = "Jake",
                age = 33,
                location = "Austin",
                profileImageUrl = "https://randomuser.me/api/portraits/men/8.jpg",
                compatibilityScore = 88,
                isOnline = true
            )
        )
        
        _uiState.value = _uiState.value.copy(
            matchProfiles = profiles,
            filteredProfiles = profiles
        )
    }

    fun searchProfiles(query: String) {
        val currentProfiles = _uiState.value.matchProfiles
        val filteredProfiles = if (query.isEmpty()) {
            currentProfiles
        } else {
            currentProfiles.filter { profile ->
                profile.name.contains(query, ignoreCase = true) ||
                profile.location.contains(query, ignoreCase = true) ||
                profile.age.toString().contains(query) ||
                "${profile.name}, ${profile.age}".contains(query, ignoreCase = true)
            }
        }
        
        _uiState.value = _uiState.value.copy(filteredProfiles = filteredProfiles)
    }
}