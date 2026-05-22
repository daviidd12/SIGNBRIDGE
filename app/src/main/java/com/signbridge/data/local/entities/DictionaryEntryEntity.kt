package com.signbridge.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dictionary_entries")
data class DictionaryEntryEntity(
    @PrimaryKey val word: String,
    val meaning: String,
    val videoUrl: String? = null
)
