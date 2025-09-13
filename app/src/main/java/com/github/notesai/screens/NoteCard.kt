package com.github.notesai.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.notesai.data.Note

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun NoteCard(note: Note = Note(1,"13:10, 5th Sept","gym updates", "Health","back trained")) {
    Card(
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = note.heading,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = note.timing,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Column(modifier = Modifier.padding(top = 8.dp)) {
                Text("Note:", fontWeight = FontWeight.Bold)
                Text(note.summary, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}