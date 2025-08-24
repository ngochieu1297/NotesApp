package com.example.notesapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "note")
data class LocalNote(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val title: String,
    val content: String,
    val isPin: Boolean,
    val dateTime: Long,
)
