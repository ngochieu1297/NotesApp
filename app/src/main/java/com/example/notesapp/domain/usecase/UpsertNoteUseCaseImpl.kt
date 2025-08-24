package com.example.notesapp.domain.usecase

import com.example.notesapp.domain.mapper.LocalNoteMapper
import com.example.notesapp.domain.model.NoteItemType
import com.example.notesapp.domain.repository.NoteRepository
import javax.inject.Inject

class UpsertNoteUseCaseImpl @Inject constructor(
    private val noteRepository: NoteRepository,
    private val mapper: LocalNoteMapper,
) : UpsertNoteUseCase {
    override suspend fun invoke(note: NoteItemType.Note) {
        noteRepository.upsertNote(mapper.mapToLocalNote(note))
    }
}
