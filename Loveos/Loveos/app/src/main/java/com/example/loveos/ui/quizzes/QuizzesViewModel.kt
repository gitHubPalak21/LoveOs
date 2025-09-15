package com.example.loveos.ui.quizzes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.data.repository.QuizRepositoryInterface
import com.example.loveos.data.repository.AuthRepository
import com.example.loveos.di.OfflineMode
import com.example.loveos.domain.model.Quiz
import com.example.loveos.domain.model.QuizResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuizzesUiState(
    val quizzes: List<Quiz> = emptyList(),
    val completedQuizIds: Set<String> = emptySet(),
    val currentQuiz: Quiz? = null,
    val currentQuestionIndex: Int = 0,
    val selectedAnswers: Map<String, String> = emptyMap(),
    val isLoading: Boolean = false,
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class QuizzesViewModel @Inject constructor(
    @OfflineMode private val quizRepository: QuizRepositoryInterface,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizzesUiState())
    val uiState: StateFlow<QuizzesUiState> = _uiState.asStateFlow()

    init {
        loadQuizzes()
        loadCompletedQuizzes()
    }

    fun loadQuizzes() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            quizRepository.getQuizzes().first().fold(
                onSuccess = { quizzes ->
                    _uiState.value = _uiState.value.copy(
                        quizzes = quizzes,
                        isLoading = false
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Failed to load quizzes: ${error.message}"
                    )
                }
            )
        }
    }

    private fun loadCompletedQuizzes() {
        viewModelScope.launch {
            val currentUser = authRepository.currentUser
            if (currentUser != null) {
                quizRepository.getUserQuizResults(currentUser.uid).first().fold(
                    onSuccess = { results ->
                        val completedIds = results.map { it.quizId }.toSet()
                        _uiState.value = _uiState.value.copy(completedQuizIds = completedIds)
                    },
                    onFailure = { /* Handle error silently for now */ }
                )
            }
        }
    }

    fun startQuiz(quiz: Quiz) {
        _uiState.value = _uiState.value.copy(
            currentQuiz = quiz,
            currentQuestionIndex = 0,
            selectedAnswers = emptyMap()
        )
    }

    fun selectAnswer(questionId: String, answer: String) {
        val updatedAnswers = _uiState.value.selectedAnswers.toMutableMap()
        updatedAnswers[questionId] = answer
        _uiState.value = _uiState.value.copy(selectedAnswers = updatedAnswers)
    }

    fun nextQuestion() {
        val currentIndex = _uiState.value.currentQuestionIndex
        val maxIndex = _uiState.value.currentQuiz?.questions?.size?.minus(1) ?: 0
        if (currentIndex < maxIndex) {
            _uiState.value = _uiState.value.copy(currentQuestionIndex = currentIndex + 1)
        }
    }

    fun previousQuestion() {
        val currentIndex = _uiState.value.currentQuestionIndex
        if (currentIndex > 0) {
            _uiState.value = _uiState.value.copy(currentQuestionIndex = currentIndex - 1)
        }
    }

    fun completeQuiz() {
        viewModelScope.launch {
            val currentUser = authRepository.currentUser
            val currentQuiz = _uiState.value.currentQuiz
            
            if (currentUser != null && currentQuiz != null) {
                _uiState.value = _uiState.value.copy(isSubmitting = true)
                
                val quizResult = QuizResult(
                    quizId = currentQuiz.id,
                    userId = currentUser.uid,
                    answers = _uiState.value.selectedAnswers,
                    score = calculateScore(_uiState.value.selectedAnswers),
                    completedAt = System.currentTimeMillis()
                )

                quizRepository.saveQuizResult(quizResult).first().fold(
                    onSuccess = {
                        val updatedCompletedIds = _uiState.value.completedQuizIds + currentQuiz.id
                        _uiState.value = _uiState.value.copy(
                            currentQuiz = null,
                            currentQuestionIndex = 0,
                            selectedAnswers = emptyMap(),
                            completedQuizIds = updatedCompletedIds,
                            isSubmitting = false
                        )
                    },
                    onFailure = { error ->
                        _uiState.value = _uiState.value.copy(
                            isSubmitting = false,
                            errorMessage = "Failed to save quiz result: ${error.message}"
                        )
                    }
                )
            }
        }
    }

    private fun calculateScore(answers: Map<String, String>): Int {
        // Simple scoring logic - in a real app, this would be more sophisticated
        return answers.size * 10
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}
