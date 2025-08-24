package com.example.notesapp.domain.usecase

import androidx.paging.PagingData
import com.example.notesapp.domain.model.NoteItemType
import kotlinx.coroutines.flow.Flow

interface GetAllNotesUseCase {
    operator fun invoke(): Flow<PagingData<NoteItemType>>
}
