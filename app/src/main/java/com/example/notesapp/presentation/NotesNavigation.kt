package com.example.notesapp.presentation

import kotlinx.serialization.Serializable

sealed class NotesRoute {
    @Serializable
    object Home : NotesRoute()

    @Serializable
    data class AddEdit(
        val noteId: Int?,
        val content: String,
        val title: String,
    ) : NotesRoute()
}
