package com.github.notesai.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.github.notesai.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search

data class Category(
    val name: String,
    val imageRes: Int
)

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        NotesList(navController)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AddANoteButton(navController)
            QueryNoteButton(navController)
        }
    }

}

@Composable
fun NotesList(navController: NavController) {

    val categoryList: List<Category> = listOf(
        Category("Tasks", R.drawable.task),
        Category("Work & Study", R.drawable.work),
        Category("Health", R.drawable.health),
        Category("Finance", R.drawable.finance),
        Category("Personal Journal", R.drawable.journal),
        Category("Miscellaneous", R.drawable.miscelleneous)
    )
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(categoryList) { item ->
            GridItem(category = item, navController)
        }
    }
}

@Composable
fun GridItem(category: Category, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable { navController.navigate("category/${category.name}") },
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        shape = RoundedCornerShape(24.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = category.imageRes),
                contentDescription = category.name,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = category.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1
            )
        }
    }
}

@Composable
fun AddANoteButton(navController: NavController) {
    ExtendedFloatingActionButton(
        onClick = { navController.navigate("addNote") },
        icon = { Icon(Icons.Filled.Add, contentDescription = "Add note") },
        text = { Text("Add Note") },
        modifier = Modifier.padding(10.dp),
        elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 2.dp)
    )
}

@Composable
fun QueryNoteButton(navController: NavController) {
    ExtendedFloatingActionButton(
        onClick = { navController.navigate("query") },
        icon = { Icon(Icons.Filled.Search, contentDescription = "Query note") },
        text = { Text("Query Note") },
        modifier = Modifier.padding(10.dp),
        elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 2.dp)
    )
}