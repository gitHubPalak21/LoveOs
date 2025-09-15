package com.example.loveos.ui.games

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loveos.domain.model.Game
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GamesViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow(GamesUiState())
    val uiState: StateFlow<GamesUiState> = _uiState.asStateFlow()
    
    fun loadGames() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // Real web-based games that couples can play together
                val games = listOf(
                    // Would You Rather Games
                    Game(
                        id = "1",
                        title = "Would You Rather App",
                        description = "Choose between two interesting options and discover each other's preferences",
                        category = "🎮 Would You Rather",
                        difficulty = "Easy",
                        estimatedTime = "15-30 min",
                        imageUrl = null,
                        gameUrl = "https://wouldyourather.app"
                    ),
                    Game(
                        id = "2",
                        title = "Would You Rather IO",
                        description = "Interactive would you rather questions for couples",
                        category = "🎮 Would You Rather",
                        difficulty = "Easy",
                        estimatedTime = "10-25 min",
                        imageUrl = null,
                        gameUrl = "https://wouldurather.io"
                    ),
                    Game(
                        id = "3",
                        title = "PsyCat Would You Rather",
                        description = "Psychology-based would you rather questions",
                        category = "🎮 Would You Rather",
                        difficulty = "Medium",
                        estimatedTime = "20-35 min",
                        imageUrl = null,
                        gameUrl = "https://psycatgames.com/app/would-you-rather/"
                    ),
                    Game(
                        id = "4",
                        title = "Vorens Would You Rather",
                        description = "Creative and fun would you rather scenarios",
                        category = "🎮 Would You Rather",
                        difficulty = "Easy",
                        estimatedTime = "15-30 min",
                        imageUrl = null,
                        gameUrl = "https://vorensstudios.com/would-you-rather/"
                    ),
                    Game(
                        id = "5",
                        title = "Would You App",
                        description = "Simple and engaging would you rather questions",
                        category = "🎮 Would You Rather",
                        difficulty = "Easy",
                        estimatedTime = "10-20 min",
                        imageUrl = null,
                        gameUrl = "https://wouldyou.app"
                    ),
                    Game(
                        id = "6",
                        title = "RrRather",
                        description = "Community-driven would you rather questions",
                        category = "🎮 Would You Rather",
                        difficulty = "Medium",
                        estimatedTime = "20-40 min",
                        imageUrl = null,
                        gameUrl = "https://rrrather.com"
                    ),
                    
                    // Memory & Matching Games
                    Game(
                        id = "7",
                        title = "Memory Matching",
                        description = "Test your memory skills together with matching games",
                        category = "🧠 Memory Games",
                        difficulty = "Medium",
                        estimatedTime = "10-15 min",
                        imageUrl = null,
                        gameUrl = "https://memorymatching.com"
                    ),
                    Game(
                        id = "8",
                        title = "Memozor",
                        description = "Classic memory games to challenge each other",
                        category = "🧠 Memory Games",
                        difficulty = "Medium",
                        estimatedTime = "15-25 min",
                        imageUrl = null,
                        gameUrl = "https://www.memozor.com"
                    ),
                    Game(
                        id = "9",
                        title = "Match the Memory",
                        description = "Fun memory matching challenges for couples",
                        category = "🧠 Memory Games",
                        difficulty = "Easy",
                        estimatedTime = "10-20 min",
                        imageUrl = null,
                        gameUrl = "https://matchthememory.com"
                    ),
                    Game(
                        id = "10",
                        title = "Poki Matching Games",
                        description = "Various matching games to play together",
                        category = "🧠 Memory Games",
                        difficulty = "Easy",
                        estimatedTime = "15-30 min",
                        imageUrl = null,
                        gameUrl = "https://poki.com/en/matching"
                    ),
                    
                    // Trivia & Quiz Games
                    Game(
                        id = "11",
                        title = "Sporcle",
                        description = "Thousands of trivia quizzes to test your knowledge together",
                        category = "📚 Trivia & Quiz",
                        difficulty = "Hard",
                        estimatedTime = "20-45 min",
                        imageUrl = null,
                        gameUrl = "https://www.sporcle.com"
                    ),
                    Game(
                        id = "12",
                        title = "JetPunk",
                        description = "Geography, history, and general knowledge quizzes",
                        category = "📚 Trivia & Quiz",
                        difficulty = "Hard",
                        estimatedTime = "15-35 min",
                        imageUrl = null,
                        gameUrl = "https://www.jetpunk.com"
                    ),
                    Game(
                        id = "13",
                        title = "Wikitrivia",
                        description = "Wikipedia-based trivia questions",
                        category = "📚 Trivia & Quiz",
                        difficulty = "Medium",
                        estimatedTime = "10-25 min",
                        imageUrl = null,
                        gameUrl = "https://wikitrivia.tomjwatson.com"
                    ),
                    Game(
                        id = "14",
                        title = "Google Feud",
                        description = "Guess the most popular Google searches",
                        category = "📚 Trivia & Quiz",
                        difficulty = "Medium",
                        estimatedTime = "15-30 min",
                        imageUrl = null,
                        gameUrl = "https://www.googlefeud.com"
                    )
                )
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    games = games,
                    errorMessage = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load games: ${e.message}"
                )
            }
        }
    }
    
    fun startGame(game: Game) {
        // Handle game start - could navigate to game detail or start game flow
        // For now, just show a toast message
        viewModelScope.launch {
            // This would typically navigate to a game detail screen or start the game
            // For now, we'll just update the state to show the game was selected
            _uiState.value = _uiState.value.copy(
                errorMessage = "Starting ${game.title}... (Feature coming soon!)"
            )
        }
    }
}

data class GamesUiState(
    val isLoading: Boolean = false,
    val games: List<Game> = emptyList(),
    val errorMessage: String? = null
)
