package com.signbridge.data.repository

import com.signbridge.data.local.dao.TranslationDao
import com.signbridge.data.local.entities.TranslationEntity
import com.signbridge.domain.repository.TranslationRepository
import kotlinx.coroutines.flow.Flow

class TranslationRepositoryImpl(
    private val translationDao: TranslationDao
) : TranslationRepository {
    override fun getAllTranslations(): Flow<List<TranslationEntity>> = translationDao.getAllTranslations()
    override suspend fun insertTranslation(translation: TranslationEntity) = translationDao.insertTranslation(translation)
    override suspend fun deleteTranslation(translation: TranslationEntity) = translationDao.deleteTranslation(translation)
    override fun getFavorites(): Flow<List<TranslationEntity>> = translationDao.getFavoriteTranslations()
}
