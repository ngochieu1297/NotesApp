package com.example.notesapp.presentation.add_edit_note

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.domain.model.NoteItemType
import com.example.notesapp.domain.usecase.UpsertNoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(
    saveSateHandle: SavedStateHandle,
    val upsertNoteUseCase: UpsertNoteUseCase,
) : ViewModel() {
    private val _titleString = MutableStateFlow("")
    val titleString = _titleString.asStateFlow()

    private val _contentString = MutableStateFlow("")
    val contentString = _contentString.asStateFlow()

    private val _events = MutableSharedFlow<Unit>()
    val events = _events.asSharedFlow()

    private val noteId = saveSateHandle["noteId"] ?: 0
    private val content = saveSateHandle["content"] ?: ""
    private val title = saveSateHandle["title"] ?: ""

    init {
        _titleString.value = title
        _contentString.value = content
    }

    fun insertOrUpdateNote() {
        viewModelScope.launch {
            upsertNoteUseCase.invoke(
                NoteItemType.Note(
                    id = noteId,
                    title = _titleString.value,
                    content = _contentString.value,
                    date = System.currentTimeMillis(),
                )
            )
            _events.emit(Unit)
        }
    }

    fun updateTitleString(titleString: String) {
        _titleString.value = titleString
    }

    fun updateContentString(contentString: String) {
        _contentString.value = contentString
    }
}
