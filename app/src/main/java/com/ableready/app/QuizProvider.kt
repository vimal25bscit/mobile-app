package com.ableready.app

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

object QuizProvider {

    fun getQuestions(): List<QuizQuestion> = listOf(
        QuizQuestion(
            question = "How many days of water and food should an emergency go-bag cover?",
            options = listOf("1 day", "3 days (72 hours)", "14 days"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "During a fire or earthquake, what should you NEVER use to evacuate?",
            options = listOf("Elevators", "Ground-floor exits", "Accessible ramps"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "What is the safest action during an earthquake if you use a wheelchair?",
            options = listOf("Move near windows", "Lock brakes, cover head & neck", "Use the elevator"),
            correctIndex = 1
        ),
        QuizQuestion(
            question = "Which item helps Deaf or hard-of-hearing individuals receive emergency alerts?",
            options = listOf("Visual flash & vibration alerts", "Turning off phone", "Removing batteries"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "Why should power-dependent medical devices be registered with your utility?",
            options = listOf("For priority power restoration", "For lower internet bills", "For faster mail delivery"),
            correctIndex = 0
        )
    )
}
