package com.example.notesapp.domain.mapper

import com.example.notesapp.data.model.LocalNote
import com.example.notesapp.domain.model.NoteItemType
import javax.inject.Inject

class LocalNoteMapperImpl @Inject constructor() : LocalNoteMapper {
    override fun mapToLocalNote(note: NoteItemType.Note): LocalNote {
        return LocalNote(
            id = note.id,
            title = note.title,
            content = note.content,
            isPin = false,
            dateTime = System.currentTimeMillis()
        )
    }
}
