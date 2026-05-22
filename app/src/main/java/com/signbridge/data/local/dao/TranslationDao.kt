package com.signbridge.data.local.dao

import androidx.room.*
import com.signbridge.data.local.entities.TranslationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TranslationDao {
    @Query("SELECT * FROM translation_sessions ORDER BY timestamp DESC")
    fun getAllTranslations(): Flow<List<TranslationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTranslation(translation: TranslationEntity)

    @Delete
    suspend fun deleteTranslation(translation: TranslationEntity)

    @Update
    suspend fun updateTranslation(translation: TranslationEntity)

    @Query("SELECT * FROM translation_sessions WHERE isFavorite = 1")
    fun getFavoriteTranslations(): Flow<List<TranslationEntity>>
}
