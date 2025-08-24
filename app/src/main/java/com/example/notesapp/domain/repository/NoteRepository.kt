package com.example.notesapp.domain.repository

import androidx.paging.PagingData
import com.example.notesapp.data.model.LocalNote
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getAllNotes(): Flow<PagingData<LocalNote>>

    suspend fun upsertNote(note: LocalNote)

    suspend fun deleteNote(noteId: Int)
}
