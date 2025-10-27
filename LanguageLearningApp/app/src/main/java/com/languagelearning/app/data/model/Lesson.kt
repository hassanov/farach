package com.languagelearning.app.data.model

data class Lesson(
    val id: String = "",
    val courseId: String = "",
    val title: String = "",
    val description: String = "",
    val type: LessonType = LessonType.VOCABULARY,
    val level: CourseLevel = CourseLevel.A1,
    val duration: Int = 0, // in minutes
    val points: Int = 0,
    val isCompleted: Boolean = false,
    val isLocked: Boolean = true,
    val order: Int = 0,
    val content: LessonContent = LessonContent()
)

enum class LessonType {
    VOCABULARY,
    GRAMMAR,
    LISTENING,
    SPEAKING,
    READING,
    WRITING,
    QUIZ
}

data class LessonContent(
    val text: String = "",
    val audioUrl: String = "",
    val videoUrl: String = "",
    val imageUrl: String = "",
    val exercises: List<Exercise> = emptyList()
)

data class Exercise(
    val id: String = "",
    val question: String = "",
    val type: ExerciseType = ExerciseType.MULTIPLE_CHOICE,
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val explanation: String = ""
)

enum class ExerciseType {
    MULTIPLE_CHOICE,
    FILL_IN_BLANK,
    MATCHING,
    TRANSLATION,
    PRONUNCIATION,
    LISTENING_COMPREHENSION
}
