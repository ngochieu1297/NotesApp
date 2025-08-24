package com.example.notesapp.domain.mapper

import com.example.notesapp.data.model.LocalNote
import com.example.notesapp.domain.model.NoteItemType

interface LocalNoteMapper {
    fun mapToLocalNote(note: NoteItemType.Note): LocalNote
}
