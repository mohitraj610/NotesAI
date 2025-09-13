package com.github.notesai.repository

import android.util.Log
import com.github.notesai.BuildConfig
import com.aallam.openai.api.BetaOpenAI
import com.aallam.openai.api.chat.ChatCompletion
import com.aallam.openai.api.chat.ChatCompletionRequest
import com.aallam.openai.api.chat.ChatMessage
import com.aallam.openai.api.chat.ChatRole
import com.aallam.openai.api.model.ModelId
import com.aallam.openai.client.OpenAI
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OpenAIImpl @Inject constructor() {
    private val openAI =
        OpenAI(BuildConfig.OPENAI_API_KEY)

    @OptIn(BetaOpenAI::class)
    suspend fun getChatGptResponse(query: String): String {
        try {
            val chatCompletionRequest = ChatCompletionRequest(
                model = ModelId("gpt-4o-mini"),
                messages = listOf(
                    ChatMessage(
                        role = ChatRole.User,
                        content = query
                    )
                )
            )

            val completion: ChatCompletion = openAI.chatCompletion(chatCompletionRequest)

            val response = completion.choices.first().message?.content

            return response!!

        } catch (e: Exception) {
            Log.d("Mohit", "ERROR: ${e.cause?.message ?: ""}")
            return "ERROR"
        }
    }
}