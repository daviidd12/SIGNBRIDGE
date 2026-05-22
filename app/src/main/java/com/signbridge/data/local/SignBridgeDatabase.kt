package com.signbridge.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.signbridge.data.local.dao.TranslationDao
import com.signbridge.data.local.entities.DictionaryEntryEntity
import com.signbridge.data.local.entities.FavoriteEntity
import com.signbridge.data.local.entities.TranslationEntity

@Database(
    entities = [TranslationEntity::class, FavoriteEntity::class, DictionaryEntryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SignBridgeDatabase : RoomDatabase() {
    abstract fun translationDao(): TranslationDao
}
