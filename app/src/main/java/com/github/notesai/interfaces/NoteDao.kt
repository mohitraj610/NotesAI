package com.github.notesai.interfaces

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.github.notesai.data.Note
import kotlinx.coroutines.flow.StateFlow

@Dao
interface NoteDao {

    @Insert
    suspend fun addNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("Select * from note")
    suspend fun getAllNote(): List<Note>

    @Query("Delete from note")
    suspend fun deleteAllNote()

    @Query("Select * from note Where category=:categorySelected")
    suspend fun categoryNote(categorySelected: String): List<Note>

    @Query("Delete from note Where category=:categorySelected")
    suspend fun deleteCategoryNote(categorySelected: String)
}