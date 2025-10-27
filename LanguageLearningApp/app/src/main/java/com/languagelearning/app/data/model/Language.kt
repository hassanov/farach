package com.languagelearning.app.data.model

data class Language(
    val code: String,
    val name: String,
    val nativeName: String,
    val flag: String
)

object Languages {
    val availableLanguages = listOf(
        Language("en", "English", "English", "🇬🇧"),
        Language("es", "Spanish", "Español", "🇪🇸"),
        Language("fr", "French", "Français", "🇫🇷"),
        Language("de", "German", "Deutsch", "🇩🇪"),
        Language("it", "Italian", "Italiano", "🇮🇹"),
        Language("pt", "Portuguese", "Português", "🇵🇹"),
        Language("ru", "Russian", "Русский", "🇷🇺"),
        Language("zh", "Chinese", "中文", "🇨🇳"),
        Language("ja", "Japanese", "日本語", "🇯🇵"),
        Language("ko", "Korean", "한국어", "🇰🇷"),
        Language("ar", "Arabic", "العربية", "🇸🇦"),
        Language("hi", "Hindi", "हिन्दी", "🇮🇳"),
        Language("tr", "Turkish", "Türkçe", "🇹🇷"),
        Language("nl", "Dutch", "Nederlands", "🇳🇱"),
        Language("pl", "Polish", "Polski", "🇵🇱"),
        Language("sv", "Swedish", "Svenska", "🇸🇪"),
        Language("no", "Norwegian", "Norsk", "🇳🇴"),
        Language("da", "Danish", "Dansk", "🇩🇰"),
        Language("fi", "Finnish", "Suomi", "🇫🇮"),
        Language("el", "Greek", "Ελληνικά", "🇬🇷")
    )
    
    val greetings = mapOf(
        "en" to "Hello",
        "es" to "Hola",
        "fr" to "Bonjour",
        "de" to "Hallo",
        "it" to "Ciao",
        "pt" to "Olá",
        "ru" to "Привет",
        "zh" to "你好",
        "ja" to "こんにちは",
        "ko" to "안녕하세요",
        "ar" to "مرحبا",
        "hi" to "नमस्ते",
        "tr" to "Merhaba",
        "nl" to "Hallo",
        "pl" to "Cześć",
        "sv" to "Hej",
        "no" to "Hei",
        "da" to "Hej",
        "fi" to "Hei",
        "el" to "Γεια"
    )
}
