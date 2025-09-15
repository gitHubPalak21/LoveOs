package com.example.loveos.domain.model

data class Quiz(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val questions: List<Question> = emptyList(),
    val category: String = ""
)

data class Question(
    val id: String = "",
    val text: String = "",
    val options: List<String> = emptyList(),
    val type: QuestionType = QuestionType.MULTIPLE_CHOICE
)

enum class QuestionType {
    MULTIPLE_CHOICE,
    SCALE,
    TEXT
}

data class QuizResult(
    val quizId: String = "",
    val userId: String = "",
    val answers: Map<String, String> = emptyMap(),
    val score: Int = 0,
    val completedAt: Long = System.currentTimeMillis()
)
