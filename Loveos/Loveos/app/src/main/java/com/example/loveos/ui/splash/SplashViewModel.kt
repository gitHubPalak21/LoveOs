package com.example.loveos.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.data.repository.AuthRepository
import com.example.loveos.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    sealed class NavigationState {
        object Loading : NavigationState()
        object ToOnboarding : NavigationState()
        object ToDashboard : NavigationState()
    }

    private val _navigationState = MutableStateFlow<NavigationState>(NavigationState.Loading)
    val navigationState: StateFlow<NavigationState> = _navigationState.asStateFlow()

    fun checkUserStatus() {
        viewModelScope.launch {
            try {
                val currentUser = authRepository.currentUser
                if (currentUser != null) {
                    // User is logged in, check if onboarding is complete
                    val userProfile = userRepository.getUserProfile(currentUser.uid)
                    if (userProfile != null && userProfile.isOnboardingComplete) {
                        _navigationState.value = NavigationState.ToDashboard
                    } else {
                        _navigationState.value = NavigationState.ToOnboarding
                    }
                } else {
                    _navigationState.value = NavigationState.ToOnboarding
                }
            } catch (e: Exception) {
                _navigationState.value = NavigationState.ToOnboarding
            }
        }
    }
}
