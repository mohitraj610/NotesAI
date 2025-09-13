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
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import org.json.JSONObject
import java.util.Locale

@HiltViewModel
class AddNoteViewModel @Inject constructor(
    private val repo: NoteRepo,
    private val savedStateHandle: SavedStateHandle,
    private val openAIImpl: OpenAIImpl
) : ViewModel() {

    private val _note = MutableStateFlow<String>("Click on the above mic button")
    val note: StateFlow<String>
        get() = _note

    private val _response = MutableStateFlow<String>("")
    val response: StateFlow<String>
        get() = _response

    fun updateNote(note: String) {
        _note.value = note
    }


    suspend fun generate() {

        val current = LocalDateTime.now()
        val day = current.dayOfMonth
        val suffix = when {
            day in 11..13 -> "th"
            day % 10 == 1 -> "st"
            day % 10 == 2 -> "nd"
            day % 10 == 3 -> "rd"
            else -> "th"
        }
        val monthFormatter = DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH)
        val month = current.format(monthFormatter)
        val formatted = "$day$suffix $month"

        viewModelScope.launch {
            val response = openAIImpl.getChatGptResponse(writeQuery())
            _response.value = "Note: ${getSummary(response)}"
            if (response != "ERROR") repo.insertNote(
                Note(
                    timing = formatted,
                    heading= getHeading(response),
                    category = getCategory(response),
                    summary = getSummary(response)
                )
            )
            else _response.value = "Got error response from AI"
        }
    }

    fun submit(navController: NavController){
        navController.navigate("home")
    }

    private fun writeQuery(): String {
        val prompt: String =
            "Write heading(2-3 words), category among these 6 categories(Tasks,Work & Study,Health,Finance,Personal Journal,Miscellaneous) and summary(5-10 words) return **pure JSON only**, without markdown or extra characters. like Json for task: " + _note.value
        return prompt
    }

    private fun getHeading(response: String): String {
        val jsonObject = JSONObject(response)
        val heading = jsonObject.getString("heading")
        return heading
    }

    private fun getSummary(response: String): String {
        val jsonObject = JSONObject(response)
        val summary = jsonObject.getString("summary")
        return summary
    }

    private fun getCategory(response: String): String {
        val jsonObject = JSONObject(response)
        val summary = jsonObject.getString("category")
        return summary
    }
}