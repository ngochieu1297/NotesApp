package com.example.notesapp.presentation.note

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.notesapp.domain.usecase.DeleteNoteUseCase
import com.example.notesapp.domain.usecase.GetAllNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    getAllNotesUseCase: GetAllNotesUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
) : ViewModel() {
    val allNotes = getAllNotesUseCase
        .invoke()
        .cachedIn(viewModelScope)

    fun deleteNote(noteId: Int) {
        viewModelScope.launch {
            deleteNoteUseCase.invoke(noteId)
        }
    }
}
