package com.student.todoapp.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Использование ИИ
 * Hugging Face Inference API — генерирует описание задачи.
 */
@Singleton
class GeminiRepository @Inject constructor() {

    private val client = OkHttpClient()
    private val apiKey = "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"
    private val url = "https://router.huggingface.co/v1/chat/completions"

    suspend fun generateDescription(todoTitle: String): Result<String> =
        withContext(Dispatchers.IO) {
            try {
                val json = JSONObject().apply {
                    put("model", "Qwen/Qwen2.5-72B-Instruct")
                    put("messages", JSONArray().apply {
                        put(JSONObject().apply {
                            put("role", "system")
                            put("content", "You are a helpful assistant. Write short task descriptions in Russian (1-2 sentences). Only the description text, nothing else.")
                        })
                        put(JSONObject().apply {
                            put("role", "user")
                            put("content", "Напиши описание для задачи: \"$todoTitle\"")
                        })
                    })
                    put("max_tokens", 100)
                }

                val body = json.toString().toRequestBody("application/json".toMediaType())

                val request = Request.Builder()
                    .url(url)
                    .addHeader("Authorization", "Bearer $apiKey")
                    .addHeader("Content-Type", "application/json")
                    .post(body)
                    .build()

                val response = client.newCall(request).execute()
                val responseBody = response.body?.string() ?: ""

                if (response.isSuccessful) {
                    val result = JSONObject(responseBody)
                    val text = result
                        .getJSONArray("choices")
                        .getJSONObject(0)
                        .getJSONObject("message")
                        .getString("content")
                    Result.success(text.trim())
                } else {
                    Result.failure(Exception("${response.code}: $responseBody"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}
