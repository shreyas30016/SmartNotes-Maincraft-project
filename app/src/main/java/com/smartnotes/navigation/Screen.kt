package com.smartnotes.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Auth : Screen("auth")
    object Dashboard : Screen("dashboard")
    object NoteEditor : Screen("note_editor?noteId={noteId}") {
        fun createRoute(noteId: Int = -1) = "note_editor?noteId=$noteId"
    }
    object Settings : Screen("settings")
    object About : Screen("about")
}
