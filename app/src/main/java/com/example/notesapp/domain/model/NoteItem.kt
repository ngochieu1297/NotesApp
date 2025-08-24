package com.example.notesapp.domain.model

sealed class NoteItemType {
    data class Note(
        val id: Int,
        val title: String,
        val content: String,
        val date: Long,
    ) : NoteItemType()

    data class Date(val date: String) : NoteItemType()
}
