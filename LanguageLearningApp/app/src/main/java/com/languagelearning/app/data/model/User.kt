package com.languagelearning.app.data.model

data class User(
    val id: String = "",
    val name: String = "",
    val username: String = "",
    val email: String = "",
    val age: Int = 0,
    val nativeLanguage: String = "",
    val targetLanguages: List<String> = emptyList(),
    val currentLanguage: String = "",
    val totalPoints: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lessonsCompleted: Int = 0,
    val timeSpentMinutes: Int = 0,
    val achievements: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val lastActiveAt: Long = System.currentTimeMillis()
)
