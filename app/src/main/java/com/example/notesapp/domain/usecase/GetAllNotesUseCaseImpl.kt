package com.example.notesapp.domain.usecase

import androidx.paging.PagingData
import androidx.paging.insertSeparators
import androidx.paging.map
import com.example.notesapp.domain.model.NoteItemType
import com.example.notesapp.domain.repository.NoteRepository
import com.example.notesapp.extension.convertToStringMonth
import com.example.notesapp.extension.convertToStringYear
import com.example.notesapp.extension.isSameMonth
import com.example.notesapp.extension.isSameYear
import com.example.notesapp.extension.isSameYearAndMonth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetAllNotesUseCaseImpl @Inject constructor(
    private val noteRepository: NoteRepository,
) : GetAllNotesUseCase {
    override fun invoke(): Flow<PagingData<NoteItemType>> {
        return noteRepository.getAllNotes()
            .map { pagingData ->
                pagingData.map {
                    NoteItemType.Note(
                        id = it.id,
                        title = it.title,
                        content = it.content,
                        date = it.dateTime,
                    )
                }
                    .insertSeparators { before, after ->
                        when {
                            before == null && after == null -> null
                            before == null -> {
                                if (after?.date?.isSameYear(System.currentTimeMillis()) == true) {
                                    NoteItemType.Date(after.date.convertToStringMonth())
                                } else {
                                    NoteItemType.Date(after?.date?.convertToStringYear().orEmpty())
                                }
                            }

                            after == null -> null

                            !before.date.isSameYearAndMonth(after.date) -> {
                                if (after.date.isSameYear(System.currentTimeMillis())) {
                                    if (after.date.isSameMonth(before.date)) {
                                        null
                                    } else {
                                        NoteItemType.Date(after.date.convertToStringMonth())
                                    }
                                } else {
                                    if (after.date.isSameYear(before.date)) {
                                        null
                                    } else {
                                        NoteItemType.Date(after.date.convertToStringYear())
                                    }
                                }
                            }

                            else -> null
                        }
                    }
            }
    }
}
