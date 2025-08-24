package com.example.notesapp.domain.usecase

interface DeleteNoteUseCase {
    suspend operator fun invoke(noteId: Int)
}
