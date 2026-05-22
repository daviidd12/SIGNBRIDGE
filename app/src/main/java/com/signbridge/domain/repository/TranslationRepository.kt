package com.signbridge.domain.repository

import com.signbridge.data.local.entities.TranslationEntity
import kotlinx.coroutines.flow.Flow

interface TranslationRepository {
    fun getAllTranslations(): Flow<List<TranslationEntity>>
    suspend fun insertTranslation(translation: TranslationEntity)
    suspend fun deleteTranslation(translation: TranslationEntity)
    fun getFavorites(): Flow<List<TranslationEntity>>
}
