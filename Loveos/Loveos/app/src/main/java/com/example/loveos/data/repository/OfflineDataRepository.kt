package com.example.loveos.data.repository

import com.example.loveos.domain.model.AssistantMessage
import com.example.loveos.domain.model.BondingTip
import com.example.loveos.domain.model.Question
import com.example.loveos.domain.model.Quiz
import com.example.loveos.domain.model.QuizResult
import com.example.loveos.domain.model.QuestionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OfflineDataRepository @Inject constructor() : QuizRepositoryInterface, ContentRepositoryInterface {
    
    private val dummyQuizzes = listOf(
        Quiz(
            id = "extroversion_quiz",
            title = "Extroversion Personality Assessment",
            description = "Discover your extroversion traits and social preferences",
            category = "Personality - Extroversion",
            questions = listOf(
                Question(
                    id = "EXT1",
                    text = "I am the life of the party",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT2",
                    text = "I don't talk a lot",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT3",
                    text = "I feel comfortable around people",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT4",
                    text = "I keep in the background",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT5",
                    text = "I start conversations",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT6",
                    text = "I have little to say",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT7",
                    text = "I talk to a lot of different people at parties",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT8",
                    text = "I don't like to draw attention to myself",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT9",
                    text = "I don't mind being the center of attention",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EXT10",
                    text = "I am quiet around strangers",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                )
            )
        ),
        Quiz(
            id = "neuroticism_quiz",
            title = "Neuroticism Personality Assessment",
            description = "Assess your emotional stability and stress response patterns",
            category = "Personality - Neuroticism",
            questions = listOf(
                Question(
                    id = "EST1",
                    text = "I get stressed out easily",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST2",
                    text = "I am relaxed most of the time",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST3",
                    text = "I worry about things",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST4",
                    text = "I seldom feel blue",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST5",
                    text = "I am easily disturbed",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST6",
                    text = "I get upset easily",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST7",
                    text = "I change my mood a lot",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST8",
                    text = "I have frequent mood swings",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST9",
                    text = "I get irritated easily",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "EST10",
                    text = "I often feel blue",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                )
            )
        ),
        Quiz(
            id = "agreeableness_quiz",
            title = "Agreeableness Personality Assessment",
            description = "Evaluate your tendency to be compassionate and cooperative",
            category = "Personality - Agreeableness",
            questions = listOf(
                Question(
                    id = "AGR1",
                    text = "I feel little concern for others",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR2",
                    text = "I am interested in people",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR3",
                    text = "I insult people",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR4",
                    text = "I sympathize with others feelings",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR5",
                    text = "I am not interested in other people's problems",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR6",
                    text = "I have a soft heart",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR7",
                    text = "I am not really interested in others",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR8",
                    text = "I take time out for others",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR9",
                    text = "I feel others emotions",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "AGR10",
                    text = "I make people feel at ease",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                )
            )
        ),
        Quiz(
            id = "conscientiousness_quiz",
            title = "Conscientiousness Personality Assessment",
            description = "Measure your organization, responsibility, and self-discipline",
            category = "Personality - Conscientiousness",
            questions = listOf(
                Question(
                    id = "CSN1",
                    text = "I am always prepared",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN2",
                    text = "I leave my belongings around",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN3",
                    text = "I pay attention to details",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN4",
                    text = "I make a mess of things",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN5",
                    text = "I get chores done right away",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN6",
                    text = "I often forget to put things back in their proper place",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN7",
                    text = "I like order",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN8",
                    text = "I shirk my duties",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN9",
                    text = "I follow a schedule",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "CSN10",
                    text = "I am exacting in my work",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                )
            )
        ),
        Quiz(
            id = "openness_quiz",
            title = "Openness Personality Assessment",
            description = "Explore your openness to experience and intellectual curiosity",
            category = "Personality - Openness",
            questions = listOf(
                Question(
                    id = "OPN1",
                    text = "I have a rich vocabulary",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN2",
                    text = "I have difficulty understanding abstract ideas",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN3",
                    text = "I have a vivid imagination",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN4",
                    text = "I am not interested in abstract ideas",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN5",
                    text = "I have excellent ideas",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN6",
                    text = "I do not have a good imagination",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN7",
                    text = "I am quick to understand things",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN8",
                    text = "I use difficult words",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN9",
                    text = "I spend time reflecting on things",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
                ),
                Question(
                    id = "OPN10",
                    text = "I am full of ideas",
                    options = listOf("1. Strongly Disagree", "2. Disagree", "3. Neutral", "4. Agree", "5. Strongly Agree"),
                    type = QuestionType.SCALE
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

    private val dummyBondingTips = listOf(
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

    private val dummyAssistantMessages = listOf(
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
        // Additional general Q&A (25)
        AssistantMessage(
            id = "msg3",
            question = "We had a fight. What should I do?",
            answer = "Give yourselves a short cool-off period, then talk calmly about what happened. Use 'I' statements, listen without interrupting, acknowledge their feelings, and agree on one small step to improve. Avoid blame and focus on solutions.",
            category = "Conflict Resolution",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg4",
            question = "How do I apologize effectively?",
            answer = "Be specific about what you're apologizing for, take responsibility without excuses, validate how your partner felt, and propose what you'll do differently next time.",
            category = "Communication",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg5",
            question = "We don't have much to talk about. Any tips?",
            answer = "Try open-ended prompts about their week, goals, or favorite memories. Do small activities together (walks, cooking) to spark natural conversation. Share something personal to invite reciprocity.",
            category = "Communication",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg6",
            question = "How often should we text?",
            answer = "There’s no perfect number. Align expectations by discussing what frequency feels caring vs. overwhelming for each of you, and adjust as life schedules change.",
            category = "Boundaries",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg7",
            question = "How can we rebuild trust?",
            answer = "Agree on transparency (e.g., sharing context), keep promises, set realistic timelines, and check in regularly on progress. Consistent small actions over time rebuild credibility.",
            category = "Trust",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg8",
            question = "I'm nervous before dates. What can help?",
            answer = "Prepare 3 light topics, do a short calming routine (deep breaths, stretch), and reframe the date as a curiosity session rather than a performance.",
            category = "Dating Tips",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg9",
            question = "How do I set healthy boundaries?",
            answer = "State your needs clearly and kindly, explain your reasoning, offer alternatives when possible, and hold the boundary consistently without guilt.",
            category = "Boundaries",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg10",
            question = "They take long to reply—what should I do?",
            answer = "Assume positive intent first. Share how delayed replies make you feel and ask about their preferred communication cadence. Collaborate on a middle ground.",
            category = "Communication",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg11",
            question = "What are good second date ideas?",
            answer = "Choose something interactive but low-pressure: a museum, cooking together, a local market, or a casual class/workshop.",
            category = "Dating Tips",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg12",
            question = "How do we handle money differences?",
            answer = "Discuss budgets early, decide on fair splits (percentage-based can help), and set spending expectations for dates, gifts, and trips.",
            category = "Practical",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg13",
            question = "We have different love languages. Now what?",
            answer = "Identify each other's top love language and schedule small, consistent actions in that language weekly. Appreciation in their dialect builds connection.",
            category = "Understanding",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg14",
            question = "When is it okay to become exclusive?",
            answer = "When both of you feel aligned on values, communication feels safe, and you’re ready to invest in each other’s growth. Have an explicit conversation to avoid assumptions.",
            category = "Relationship Advice",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg15",
            question = "How do I handle jealousy?",
            answer = "Notice the trigger, name the underlying need (reassurance, time, clarity), and communicate it calmly. Build security through consistent actions and agreements.",
            category = "Emotional Health",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg16",
            question = "We are long-distance—any tips?",
            answer = "Create a communication rhythm, plan regular virtual activities, set a timeline for visits, and discuss long-term plans to stay aligned.",
            category = "Long Distance",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg17",
            question = "How do we keep the spark alive?",
            answer = "Schedule novelty: try new experiences monthly, practice appreciation daily, maintain individual hobbies, and prioritize quality time.",
            category = "Connection",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg18",
            question = "How do I end things respectfully?",
            answer = "Choose a private, calm setting. Be clear and kind, own your feelings without blaming, and avoid mixed signals after the breakup.",
            category = "Boundaries",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg19",
            question = "They want different commitment than me. What now?",
            answer = "Clarify timelines and non-negotiables. If misaligned after honest talks, consider ending kindly rather than forcing incompatible expectations.",
            category = "Relationship Advice",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg20",
            question = "How can I be a better listener?",
            answer = "Use active listening: keep eye contact, reflect back what you heard, ask clarifying questions, and validate emotions before offering solutions.",
            category = "Communication",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg21",
            question = "We keep repeating the same argument.",
            answer = "Identify the pattern and what each person is protecting (e.g., freedom, security). Set a timeout signal, then revisit with one request each.",
            category = "Conflict Resolution",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg22",
            question = "How do we balance time together and apart?",
            answer = "Share your ideal week, map priorities, and agree on minimums (e.g., two dates/week) plus solo time for hobbies and friends.",
            category = "Boundaries",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg23",
            question = "I feel anxious while dating.",
            answer = "Normalize nerves, set small goals per date, practice self-soothing (breathing, grounding), and debrief with a supportive friend after.",
            category = "Emotional Health",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg24",
            question = "What are green flags?",
            answer = "Consistent communication, kindness to others, curiosity about you, respect for boundaries, and accountability when mistakes happen.",
            category = "Safety",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg25",
            question = "How do we divide chores fairly?",
            answer = "List recurring tasks, estimate time, split based on capacity and preference, and revisit monthly. Use a shared checklist to stay on track.",
            category = "Practical",
            isFrequent = false
        ),
        AssistantMessage(
            id = "msg26",
            question = "My partner shuts down during conflict.",
            answer = "Agree on a pause-word. After cooling off, use gentle starts like 'When X happens, I feel Y and need Z'. Invite their perspective with curiosity.",
            category = "Conflict Resolution",
            isFrequent = true
        ),
        AssistantMessage(
            id = "msg27",
            question = "How do we talk about future plans?",
            answer = "Schedule a calm check-in. Discuss timelines (moving, marriage, kids), location goals, and careers. Capture agreements to revisit quarterly.",
            category = "Planning",
            isFrequent = true
        )
    )

    private val quizResults = mutableListOf<QuizResult>()

    override suspend fun getQuizzes(): Flow<Result<List<Quiz>>> = flow {
        emit(Result.success(dummyQuizzes))
    }

    override suspend fun getBondingTips(): Flow<Result<List<BondingTip>>> = flow {
        emit(Result.success(dummyBondingTips))
    }

    override suspend fun getAssistantMessages(): Flow<Result<List<AssistantMessage>>> = flow {
        emit(Result.success(dummyAssistantMessages))
    }

    override suspend fun saveQuizResult(quizResult: QuizResult): Flow<Result<Unit>> = flow {
        quizResults.add(quizResult)
        emit(Result.success(Unit))
    }

    override suspend fun getUserQuizResults(userId: String): Flow<Result<List<QuizResult>>> = flow {
        val userResults = quizResults.filter { it.userId == userId }
        emit(Result.success(userResults))
    }
}
