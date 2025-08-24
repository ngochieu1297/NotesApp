package com.example.notesapp.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.notesapp.data.model.LocalNote

@Dao
interface NoteDao {

    @Query("SELECT * FROM note ORDER BY dateTime DESC")
    fun getAllNotes(): PagingSource<Int, LocalNote>

    @Upsert
    suspend fun upsertNote(note: LocalNote)

    @Query("DELETE FROM note WHERE id = :noteId")
    suspend fun deleteNote(noteId: Int)
}
