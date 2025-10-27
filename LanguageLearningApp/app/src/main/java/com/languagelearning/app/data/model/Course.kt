package com.languagelearning.app.data.model

data class Course(
    val id: String = "",
    val languageCode: String = "",
    val languageName: String = "",
    val level: CourseLevel = CourseLevel.A1,
    val progress: Float = 0f,
    val totalLessons: Int = 0,
    val completedLessons: Int = 0,
    val isActive: Boolean = false
)

enum class CourseLevel(val displayName: String, val description: String) {
    A1("Beginner", "Basic phrases and expressions"),
    A2("Elementary", "Simple conversations"),
    B1("Intermediate", "Everyday situations"),
    B2("Upper Intermediate", "Complex discussions"),
    C1("Advanced", "Fluent expression"),
    C2("Proficient", "Native-like mastery")
}
