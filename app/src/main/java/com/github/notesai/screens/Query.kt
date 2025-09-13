package com.github.notesai.screens

import android.content.Context
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.github.notesai.R
import com.github.notesai.viewmodels.QueryViewModel
import kotlinx.coroutines.launch
import java.util.Locale


@Composable
fun QueryScreen(navController: NavController, context: Context) {

    val queryViewModel: QueryViewModel = hiltViewModel()
    val queryState by queryViewModel.query.collectAsState()
    val coroutineScope = rememberCoroutineScope()
    val responseState by queryViewModel.response.collectAsState()

    val speechRecognizerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == android.app.Activity.RESULT_OK && result.data != null) {
                val speechResult =
                    result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                queryViewModel.updateQuery(speechResult?.get(0) ?: "No Speech recoginized")
            }
        }

    LaunchedEffect(Unit) {
        queryViewModel.getAllNote()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.size(64.dp),
                shape = CircleShape,
                elevation = CardDefaults.cardElevation(3.dp),
                onClick = {
                    coroutineScope.launch {
                        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)

                        intent.putExtra(
                            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                        )
                        intent.putExtra(
                            RecognizerIntent.EXTRA_LANGUAGE,
                            Locale.getDefault()
                        )
                        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak to text")

                        try {
                            speechRecognizerLauncher.launch(intent)
                        } catch (e: Exception) {
                            queryViewModel.updateQuery("Error Launching intent")
                        }
                    }
                }
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(R.drawable.mic),
                        contentDescription = "Record",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            AnimatedVisibility(visible = queryState.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "You asked",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = queryState, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedVisibility(visible = responseState.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Answer",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = responseState, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }

            // Speak the answer when available
            SpeakText(responseState, context)
        }

        Button(
            onClick = { coroutineScope.launch { queryViewModel.askQuery(navController) } },
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Icon(imageVector = Icons.Filled.Send, contentDescription = null)
            Spacer(modifier = androidx.compose.ui.Modifier.height(0.dp))
            Text("Ask Query")
        }
    }
}

@Composable
fun SpeakText(responseState: String, context: Context) {
    // Remember TTS so it isn't recreated on every recomposition
    val textToSpeech = remember {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                Log.d("TextToSpeech", "Initialization Success")
            } else {
                Log.d("TextToSpeech", "Initialization Failed")
            }
        }
    }

    // Set language once after init
    LaunchedEffect(textToSpeech) {
        textToSpeech.language = Locale.US
    }

    // Speak whenever responseState changes
    LaunchedEffect(responseState) {
        if (responseState.isNotBlank()) {
            textToSpeech.speak(
                responseState,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "unique_id"
            )
        }
    }

    // Shutdown when Composable is disposed
    DisposableEffect(Unit) {
        onDispose {
            textToSpeech.shutdown()
        }
    }
}


