package com.example.notesapp.domain.usecase

import com.example.notesapp.domain.model.NoteItemType

interface UpsertNoteUseCase {
    suspend operator fun invoke(note: NoteItemType.Note)
}
