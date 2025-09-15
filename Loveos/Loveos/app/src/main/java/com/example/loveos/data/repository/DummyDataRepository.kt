package com.example.loveos.data.repository

import com.example.loveos.domain.model.AssistantMessage
import com.example.loveos.domain.model.BondingTip
import com.example.loveos.domain.model.Question
import com.example.loveos.domain.model.Quiz
import com.example.loveos.domain.model.QuestionType
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DummyDataRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    
    suspend fun populateDummyData() {
        try {
            populateQuizzes()
            populateBondingTips()
            populateAssistantMessages()
        } catch (e: Exception) {
            // Handle error silently for demo
        }
    }

    private suspend fun populateQuizzes() {
        val quizzes = listOf(
            Quiz(
                id = "personality_quiz",
                title = "Personality Assessment",
                description = "Discover your personality type and compatibility preferences",
                category = "Personality",
                questions = listOf(
                    Question(
                        id = "q1",
                        text = "How do you prefer to spend your free time?",
                        options = listOf("Reading a book", "Going to parties", "Outdoor activities", "Watching movies"),
                        type = QuestionType.MULTIPLE_CHOICE
                    ),
                    Question(
                        id = "q2",
                        text = "What's most important in a relationship?",
                        options = listOf("Trust", "Communication", "Shared interests", "Physical attraction"),
                        type = QuestionType.MULTIPLE_CHOICE
                    ),
                    Question(
                        id = "q3",
                        text = "How do you handle conflicts?",
                        options = listOf("Direct discussion", "Give space first", "Seek compromise", "Avoid confrontation"),
                        type = QuestionType.MULTIPLE_CHOICE
                    )
                )
            ),
            Quiz(
                id = "values_quiz",
                title = "Core Values Assessment",
                description = "Understand what matters most to you in life and relationships",
                category = "Values",
                questions = listOf(
                    Question(
                        id = "v1",
                        text = "What's your ideal weekend?",
                        options = listOf("Adventure trip", "Quiet at home", "Social gathering", "Learning something new"),
                        type = QuestionType.MULTIPLE_CHOICE
                    ),
                    Question(
                        id = "v2",
                        text = "How important is family in your life?",
                        options = listOf("Extremely important", "Very important", "Moderately important", "Not very important"),
                        type = QuestionType.MULTIPLE_CHOICE
                    )
                )
            ),
            Quiz(
                id = "communication_quiz",
                title = "Communication Style",
                description = "Learn about your communication preferences and style",
                category = "Communication",
                questions = listOf(
                    Question(
                        id = "c1",
                        text = "How do you express affection?",
                        options = listOf("Words of affirmation", "Physical touch", "Acts of service", "Quality time"),
                        type = QuestionType.MULTIPLE_CHOICE
                    ),
                    Question(
                        id = "c2",
                        text = "When making decisions, you prefer to:",
                        options = listOf("Decide quickly", "Take time to think", "Discuss with others", "Research thoroughly"),
                        type = QuestionType.MULTIPLE_CHOICE
                    )
                )
            )
        )

        quizzes.forEach { quiz ->
            firestore.collection("quizzes").document(quiz.id).set(quiz).await()
        }
    }

    private suspend fun populateBondingTips() {
        val bondingTips = listOf(
            BondingTip(
                id = "tip1",
                title = "Active Listening",
                content = "Practice active listening by giving your full attention when your partner speaks. Put away distractions, make eye contact, and respond thoughtfully to show you truly hear them.",
                category = "Communication",
                tags = listOf("listening", "communication", "attention")
            ),
            BondingTip(
                id = "tip2",
                title = "Quality Time Together",
                content = "Schedule regular one-on-one time without distractions. This could be a weekly date night, morning coffee together, or even a 15-minute daily check-in.",
                category = "Connection",
                tags = listOf("quality time", "dates", "connection")
            ),
            BondingTip(
                id = "tip3",
                title = "Express Gratitude Daily",
                content = "Make it a habit to express appreciation for your partner every day. Notice the small things they do and acknowledge them verbally.",
                category = "Appreciation",
                tags = listOf("gratitude", "appreciation", "positivity")
            ),
            BondingTip(
                id = "tip4",
                title = "Learn Each Other's Love Languages",
                content = "Discover how you and your partner prefer to give and receive love. The five love languages are: words of affirmation, acts of service, receiving gifts, quality time, and physical touch.",
                category = "Understanding",
                tags = listOf("love languages", "understanding", "compatibility")
            ),
            BondingTip(
                id = "tip5",
                title = "Create Shared Goals",
                content = "Work together on common objectives, whether it's planning a vacation, learning a new skill, or working toward a life milestone. Shared goals strengthen your bond.",
                category = "Partnership",
                tags = listOf("goals", "teamwork", "future planning")
            ),
            BondingTip(
                id = "tip6",
                title = "Handle Conflicts Constructively",
                content = "When disagreements arise, focus on the issue, not personal attacks. Use 'I' statements, listen to understand, and work together toward solutions.",
                category = "Conflict Resolution",
                tags = listOf("conflict", "resolution", "communication")
            )
        )

        bondingTips.forEach { tip ->
            firestore.collection("bonding_tips").document(tip.id).set(tip).await()
        }
    }

    private suspend fun populateAssistantMessages() {
        val assistantMessages = listOf(
            AssistantMessage(
                id = "faq1",
                question = "How does the compatibility matching work?",
                answer = "Our compatibility system analyzes your personality quiz results, values, and preferences to find potential matches. Currently, we show placeholder matches while we develop our ML recommendation engine.",
                category = "Matching",
                isFrequent = true
            ),
            AssistantMessage(
                id = "faq2",
                question = "How can I improve my profile?",
                answer = "Complete all personality quizzes, add a profile photo, and ensure your onboarding information is detailed and accurate. The more information you provide, the better matches we can suggest.",
                category = "Profile",
                isFrequent = true
            ),
            AssistantMessage(
                id = "faq3",
                question = "What should I do on a first date?",
                answer = "Choose a comfortable, public setting where you can talk and get to know each other. Coffee shops, casual restaurants, or activity-based dates like mini golf work well. Focus on being yourself and asking open-ended questions.",
                category = "Dating Tips",
                isFrequent = true
            ),
            AssistantMessage(
                id = "msg1",
                question = "How do I know if someone is right for me?",
                answer = "Look for shared values, good communication, mutual respect, and emotional compatibility. Pay attention to how they treat others and how you feel when you're together. Trust your instincts.",
                category = "Relationship Advice",
                isFrequent = false
            ),
            AssistantMessage(
                id = "msg2",
                question = "What are red flags to watch out for?",
                answer = "Be cautious of controlling behavior, disrespect toward you or others, inconsistent communication, pressure for physical intimacy, or anyone who makes you feel uncomfortable or unsafe.",
                category = "Safety",
                isFrequent = false
            ),
            AssistantMessage(
                id = "msg3",
                question = "How long should I wait before becoming exclusive?",
                answer = "There's no set timeline, but it's important to have open conversations about expectations. Some couples become exclusive after a few weeks, others take months. Communication is key.",
                category = "Relationship Milestones",
                isFrequent = false
            ),
            AssistantMessage(
                id = "msg4",
                question = "How do I deal with dating anxiety?",
                answer = "Practice self-care, set realistic expectations, and remember that dating is about finding compatibility, not impressing everyone. Take breaks when needed and consider talking to friends or a counselor.",
                category = "Mental Health",
                isFrequent = false
            )
        )

        assistantMessages.forEach { message ->
            firestore.collection("assistant_messages").document(message.id).set(message).await()
        }
    }
}
