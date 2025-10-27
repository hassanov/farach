package com.languagelearning.app.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object SignIn : Screen("sign_in")
    object SignUp : Screen("sign_up")
    object LanguageSelection : Screen("language_selection")
    object Dashboard : Screen("dashboard")
    object Lesson : Screen("lesson/{lessonId}") {
        fun createRoute(lessonId: String) = "lesson/$lessonId"
    }
    object Profile : Screen("profile")
    object Achievements : Screen("achievements")
    object Settings : Screen("settings")
}
