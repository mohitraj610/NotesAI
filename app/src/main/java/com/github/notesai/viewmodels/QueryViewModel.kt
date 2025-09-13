package com.github.notesai.viewmodels

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.github.notesai.data.Note
import com.github.notesai.repository.NoteRepo
import com.github.notesai.repository.OpenAIImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QueryViewModel @Inject constructor(
    private val repo: NoteRepo,
    private val savedStateHandle: SavedStateHandle,
    private val openAIImpl: OpenAIImpl
) : ViewModel() {

    val notes: StateFlow<List<Note>>
        get() = repo.notes

    suspend fun getAllNote() {
        viewModelScope.launch {
            repo.getAllNote()
        }
    }

    private val _query = MutableStateFlow<String>("Click on the above mic button")
    val query: StateFlow<String>
        get() = _query

    private val _response = MutableStateFlow<String>("")
    val response: StateFlow<String>
        get() = _response

    fun updateQuery(query: String) {
        _query.value = query
    }

    private fun writePrompt(): String {
        return "Provide answer based on user query: ${_query.value} and data: ${notes.value}, " +
                "where date is the timing when note is generate, heading, " +
                "category and summary of that user written note."
    }

    suspend fun askQuery(navController: NavController) {
        viewModelScope.launch {
            repo.getAllNote()
            val prompt: String = writePrompt()
            _response.value = openAIImpl.getChatGptResponse(prompt)

        }
    }
}