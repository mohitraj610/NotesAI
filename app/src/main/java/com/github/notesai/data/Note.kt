package com.github.notesai.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Note(
    @PrimaryKey(autoGenerate = true)
    val noteId: Int = 0,
    val timing: String = "",
    val heading: String = "",
    val category: String = "",
    val summary: String = ""
)
