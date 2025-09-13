package com.github.notesai.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.github.notesai.viewmodels.CategoryViewModel
import kotlin.math.truncate

@Composable
fun Category(navController: NavController, category: String){

    val categoryViewModel : CategoryViewModel = hiltViewModel()
    val notes by categoryViewModel.notes.collectAsState()

    LaunchedEffect(Unit) {
        categoryViewModel.getCategoryNote(category)
    }

    LazyColumn(
       modifier = Modifier
           .fillMaxSize()
           .padding(12.dp)
    ) {

        items(notes.asReversed()) {
            NoteCard(it)
        }
    }
}
