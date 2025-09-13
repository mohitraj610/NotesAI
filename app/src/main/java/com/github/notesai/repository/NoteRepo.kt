package com.github.notesai.repository

import androidx.lifecycle.LiveData
import com.github.notesai.dao.AppDatabase
import com.github.notesai.data.Note
import com.github.notesai.interfaces.NoteDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepo @Inject constructor(val dao: NoteDao) {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>>
        get() = _notes

    suspend fun insertNote(note: Note) {
        dao.addNote(note)
    }

    suspend fun deleteNote(note: Note) {
        dao.deleteNote(note)
    }

    suspend fun getAllNote() {
        _notes.emit(dao.getAllNote())
    }

    suspend fun deleteAllNote() {
        dao.deleteAllNote()
    }

    suspend fun getCategoryNote(category: String){
        _notes.emit(dao.categoryNote(category))
    }
}