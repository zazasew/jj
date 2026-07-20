package com.morningdigest.app.data.prefs

/**
 * The set of assistant "mascot" characters the user can pick in Settings.
 * Tapping the assistant icon on the dashboard brings the chosen one on
 * screen with its own entrance animation and a spoken daily summary.
 */
enum class MascotCharacter(val id: String, val displayName: String, val role: String, val emoji: String) {
    FOX("fox", "Finn", "Market Assistant", "🦊"),
    OWL("owl", "Owly", "Market Analyst", "🦉"),
    PANDA("panda", "Panda", "News Reporter", "🐼"),
    RABBIT("rabbit", "Robby", "Market Tracker", "🐰"),
    BULL("bull", "Bully", "Trading Assistant", "🐂"),
    CAT("cat", "Milo", "Portfolio Helper", "🐱");

    companion object {
        val DEFAULT = FOX
        fun fromId(id: String?): MascotCharacter = entries.firstOrNull { it.id == id } ?: DEFAULT
    }
}
