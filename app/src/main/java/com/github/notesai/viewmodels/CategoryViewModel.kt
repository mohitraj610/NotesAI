package com.github.notesai.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.notesai.data.Note
import com.github.notesai.repository.NoteRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val repo: NoteRepo
) : ViewModel() {

    val notes: StateFlow<List<Note>>
        get() = repo.notes

    suspend fun getCategoryNote(category: String) {
        viewModelScope.launch {
            repo.getCategoryNote(category)
        }
    }
}