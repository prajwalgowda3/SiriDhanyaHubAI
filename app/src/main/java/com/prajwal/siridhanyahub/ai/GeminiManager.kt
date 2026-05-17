package com.prajwal.siridhanyahub.ai

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object GeminiManager {

    private const val API_KEY = "AIzaSyBKqLXPVi1qEQpirP1N63PJTVkSBqOWvM0"
    private val ENDPOINT = "https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent?key=$API_KEY"

    suspend fun getNutritionResponse(prompt: String): String {
        return withContext(Dispatchers.IO) {
            try {
                val url = URL(ENDPOINT)
                val connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "POST"
                connection.setRequestProperty("Content-Type", "application/json")
                connection.doOutput = true

                val body = JSONObject().apply {
                    put("contents", JSONArray().apply {
                        put(JSONObject().apply {
                            put("parts", JSONArray().apply {
                                put(JSONObject().apply {
                                    put("text", prompt)
                                })
                            })
                        })
                    })
                }.toString()

                connection.outputStream.write(body.toByteArray())

                val responseCode = connection.responseCode
                val response = if (responseCode == 200) {
                    connection.inputStream.bufferedReader().readText()
                } else {
                    "HTTP $responseCode: " + connection.errorStream.bufferedReader().readText()
                }

                if (responseCode != 200) return@withContext response

                val json = JSONObject(response)
                json.getJSONArray("candidates")
                    .getJSONObject(0)
                    .getJSONObject("content")
                    .getJSONArray("parts")
                    .getJSONObject(0)
                    .getString("text")

            } catch (e: Exception) {
                "Error: ${e.message}"
            }
        }
    }
}