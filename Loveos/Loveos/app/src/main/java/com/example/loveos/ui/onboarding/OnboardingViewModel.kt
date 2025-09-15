package com.example.loveos.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.data.repository.AuthRepository
import com.example.loveos.data.repository.UserRepository
import com.example.loveos.domain.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OnboardingUiState(
    val currentStep: Int = 0,
    val totalSteps: Int = 4,
    val name: String = "",
    val age: Int = 0,
    val gender: String = "",
    val orientation: String = "",
    val culturalBackground: String = "",
    val faithBackground: String = "",
    val relationshipIntentions: String = "",
    val profilePhotoUrl: String = "",
    val canProceed: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    init {
        signInAnonymously()
    }

    private fun signInAnonymously() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            authRepository.signInAnonymously().first().fold(
                onSuccess = {
                    _uiState.value = _uiState.value.copy(isLoading = false)
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Failed to initialize: ${error.message}"
                    )
                }
            )
        }
    }

    fun updateName(name: String) {
        _uiState.value = _uiState.value.copy(name = name)
        updateCanProceed()
    }

    fun updateAge(age: Int) {
        _uiState.value = _uiState.value.copy(age = age)
        updateCanProceed()
    }

    fun updateGender(gender: String) {
        _uiState.value = _uiState.value.copy(gender = gender)
        updateCanProceed()
    }

    fun updateOrientation(orientation: String) {
        _uiState.value = _uiState.value.copy(orientation = orientation)
        updateCanProceed()
    }

    fun updateCulturalBackground(background: String) {
        _uiState.value = _uiState.value.copy(culturalBackground = background)
        updateCanProceed()
    }

    fun updateFaithBackground(background: String) {
        _uiState.value = _uiState.value.copy(faithBackground = background)
        updateCanProceed()
    }

    fun updateRelationshipIntentions(intentions: String) {
        _uiState.value = _uiState.value.copy(relationshipIntentions = intentions)
        updateCanProceed()
    }

    fun updateProfilePhotoUrl(photoUrl: String) {
        _uiState.value = _uiState.value.copy(profilePhotoUrl = photoUrl)
        updateCanProceed()
    }

    fun nextStep() {
        if (_uiState.value.currentStep < 3) {
            _uiState.value = _uiState.value.copy(currentStep = _uiState.value.currentStep + 1)
        }
    }

    fun previousStep() {
        if (_uiState.value.currentStep > 0) {
            _uiState.value = _uiState.value.copy(currentStep = _uiState.value.currentStep - 1)
        }
    }

    private fun updateCanProceed() {
        val canProceed = isCurrentStepValid()
        _uiState.value = _uiState.value.copy(canProceed = canProceed)
    }

    fun isCurrentStepValid(): Boolean {
        val state = _uiState.value
        return when (state.currentStep) {
            0 -> state.name.isNotBlank() && state.age > 0 && 
                 state.gender.isNotBlank()
            1 -> state.culturalBackground.isNotBlank()
            2 -> state.relationshipIntentions.isNotBlank()
            3 -> true // Photo is optional
            else -> false
        }
    }

    fun completeOnboarding(onComplete: () -> Unit) {
        viewModelScope.launch {
            val currentUser = authRepository.currentUser
            if (currentUser != null) {
                _uiState.value = _uiState.value.copy(isLoading = true)
                
                val user = User(
                    id = currentUser.uid,
                    name = _uiState.value.name,
                    age = _uiState.value.age,
                    gender = _uiState.value.gender,
                    orientation = _uiState.value.orientation,
                    culturalBackground = _uiState.value.culturalBackground,
                    faithBackground = _uiState.value.faithBackground,
                    relationshipIntentions = _uiState.value.relationshipIntentions,
                    profilePhotoUrl = _uiState.value.profilePhotoUrl,
                    isOnboardingComplete = true
                )

                userRepository.saveUser(user).first().fold(
                    onSuccess = {
                        _uiState.value = _uiState.value.copy(isLoading = false)
                        onComplete()
                    },
                    onFailure = { error ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            errorMessage = "Failed to save profile: ${error.message}"
                        )
                    }
                )
            }
        }
    }
}
