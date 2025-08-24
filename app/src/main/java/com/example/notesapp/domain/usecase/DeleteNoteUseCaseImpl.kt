package com.example.notesapp.domain.usecase

import com.example.notesapp.domain.repository.NoteRepository
import javax.inject.Inject

class DeleteNoteUseCaseImpl @Inject constructor(
    private val noteRepository: NoteRepository
) : DeleteNoteUseCase {
    override suspend fun invoke(noteId: Int) {
        noteRepository.deleteNote(noteId)
    }
}
