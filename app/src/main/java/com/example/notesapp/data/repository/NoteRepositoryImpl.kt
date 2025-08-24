package com.example.notesapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.notesapp.common.ConstantValue
import com.example.notesapp.data.local.NoteDao
import com.example.notesapp.data.model.LocalNote
import com.example.notesapp.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(
    private val noteDao: NoteDao,
) : NoteRepository {
    override fun getAllNotes(): Flow<PagingData<LocalNote>> {
        return Pager(
            config = PagingConfig(
                pageSize = ConstantValue.PAGE_SIZE,
                enablePlaceholders = false,
            ),
            pagingSourceFactory = { noteDao.getAllNotes() }
        ).flow
    }

    override suspend fun upsertNote(note: LocalNote) {
        noteDao.upsertNote(note)
    }

    override suspend fun deleteNote(noteId: Int) {
        noteDao.deleteNote(noteId)
    }
}
