package com.example.task_4.data

import androidx.room.TypeConverter
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

object Converters {
    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    @JvmStatic
    fun fromStringList(list: List<String>?): String =
        list?.let { json.encodeToString(ListSerializer(String.Companion.serializer()), it) } ?: "[]"

    @TypeConverter
    @JvmStatic
    fun toStringList(data: String?): List<String> =
        if (data.isNullOrBlank()) emptyList()
        else try {
            json.decodeFromString(ListSerializer(String.serializer()), data)
        } catch (e: Exception) {
            emptyList()
        }
}