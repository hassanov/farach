package com.languagelearning.app.data.model

data class Achievement(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val icon: String = "",
    val points: Int = 0,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long = 0,
    val category: AchievementCategory = AchievementCategory.GENERAL
)

enum class AchievementCategory {
    GENERAL,
    STREAK,
    LESSONS,
    POINTS,
    LEVEL,
    SPECIAL
}

object Achievements {
    val predefinedAchievements = listOf(
        Achievement(
            id = "first_lesson",
            title = "First Steps",
            description = "Complete your first lesson",
            icon = "🎯",
            points = 10,
            category = AchievementCategory.LESSONS
        ),
        Achievement(
            id = "streak_7",
            title = "Week Warrior",
            description = "Maintain a 7-day streak",
            icon = "🔥",
            points = 50,
            category = AchievementCategory.STREAK
        ),
        Achievement(
            id = "streak_30",
            title = "Monthly Master",
            description = "Maintain a 30-day streak",
            icon = "⭐",
            points = 200,
            category = AchievementCategory.STREAK
        ),
        Achievement(
            id = "points_100",
            title = "Century Club",
            description = "Earn 100 points",
            icon = "💯",
            points = 20,
            category = AchievementCategory.POINTS
        ),
        Achievement(
            id = "points_1000",
            title = "Point Master",
            description = "Earn 1000 points",
            icon = "💎",
            points = 100,
            category = AchievementCategory.POINTS
        ),
        Achievement(
            id = "level_a1",
            title = "Beginner Graduate",
            description = "Complete A1 level",
            icon = "🎓",
            points = 150,
            category = AchievementCategory.LEVEL
        ),
        Achievement(
            id = "level_b1",
            title = "Intermediate Champion",
            description = "Complete B1 level",
            icon = "🏆",
            points = 300,
            category = AchievementCategory.LEVEL
        ),
        Achievement(
            id = "polyglot",
            title = "Polyglot",
            description = "Learn 3 languages",
            icon = "🌍",
            points = 500,
            category = AchievementCategory.SPECIAL
        )
    )
}
