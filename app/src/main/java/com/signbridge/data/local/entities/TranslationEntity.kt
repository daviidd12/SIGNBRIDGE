package com.signbridge.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "translation_sessions")
data class TranslationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val duration: Long = 0,
    val mode: String // e.g., "SignToText" or "TextToSign"
)
