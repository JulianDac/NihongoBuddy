package com.nihongobuddy.app.domain

import com.nihongobuddy.app.data.SentenceCardEntity
import com.nihongobuddy.app.data.VocabEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

/**
 * Generates varied Japanese practice sentences in batches via the Gemini API.
 * Uses only standard HttpURLConnection + org.json to keep the MVP lightweight.
 */
object GeminiSentenceClient {

    private val MODEL_CANDIDATES = listOf(
        "gemini-3.5-flash-lite",
        "gemini-flash-latest"
    )

    suspend fun generateBatch(
        apiKey: String,
        vocabList: List<VocabEntity>,
        count: Int = 5
    ): Result<List<SentenceCardEntity>> = withContext(Dispatchers.IO) {
        if (apiKey.isBlank()) {
            return@withContext Result.failure(IllegalArgumentException("Please enter your Gemini API key in Settings first."))
        }
        if (vocabList.isEmpty()) {
            return@withContext Result.failure(IllegalArgumentException("Add at least one word to your Word Bank first."))
        }

        val sampleVocab = vocabList.shuffled().take(12).joinToString("\n") {
            "- ${it.japanese} (${it.reading}): ${it.meaning}"
        }

        val prompt = """
            You are a Japanese study buddy generating short, natural review sentences for an upper-beginner learner.
            Use words from this personal vocabulary list (focus on kanji where appropriate, and keep other words simple JLPT N5/N4):
            $sampleVocab

            Generate exactly $count distinct sentences.
            Return ONLY a JSON array (no markdown fences, no commentary) where each object has:
            - "japanese": natural Japanese sentence with kanji
            - "hiraganaReading": exact full reading in hiragana only (no spaces, no punctuation, no kanji)
            - "englishMeaning": natural English translation
        """.trimIndent()

        try {
            val payload = JSONObject()
                .put(
                    "contents", JSONArray().put(
                        JSONObject().put(
                            "parts", JSONArray().put(
                                JSONObject().put("text", prompt)
                            )
                        )
                    )
                )
                .put(
                    "generationConfig", JSONObject()
                        .put("responseMimeType", "application/json")
                )

            var lastError: String? = null
            var body: String? = null

            for (model in MODEL_CANDIDATES) {
                val endpoint = URL(
                    "https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent?key=$apiKey"
                )
                val conn = (endpoint.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    setRequestProperty("Content-Type", "application/json")
                    connectTimeout = 15_000
                    readTimeout = 45_000
                    doOutput = true
                }

                OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { writer ->
                    writer.write(payload.toString())
                }

                val code = conn.responseCode
                val stream = if (code in 200..299) conn.inputStream else conn.errorStream
                val responseBody = stream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                conn.disconnect()

                if (code in 200..299) {
                    body = responseBody
                    break
                } else {
                    lastError = "Gemini API error ($code on $model): ${responseBody.take(240)}"
                    if (code != 404) {
                        return@withContext Result.failure(RuntimeException(lastError))
                    }
                }
            }

            if (body == null) {
                return@withContext Result.failure(RuntimeException(lastError ?: "No Gemini model available."))
            }

            val root = JSONObject(body)
            val text = root
                .getJSONArray("candidates")
                .getJSONObject(0)
                .getJSONObject("content")
                .getJSONArray("parts")
                .getJSONObject(0)
                .getString("text")
                .trim()
                .removePrefix("```json")
                .removePrefix("```")
                .removeSuffix("```")
                .trim()

            val array = JSONArray(text)
            val cards = mutableListOf<SentenceCardEntity>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val jp = obj.optString("japanese").trim()
                val hira = obj.optString("hiraganaReading").trim()
                val eng = obj.optString("englishMeaning").trim()
                if (jp.isNotEmpty() && hira.isNotEmpty() && eng.isNotEmpty()) {
                    cards.add(
                        SentenceCardEntity(
                            japanese = jp,
                            hiraganaReading = hira,
                            englishMeaning = eng,
                            source = "ai"
                        )
                    )
                }
            }

            if (cards.isEmpty()) {
                Result.failure(RuntimeException("AI returned no valid sentences."))
            } else {
                Result.success(cards)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
