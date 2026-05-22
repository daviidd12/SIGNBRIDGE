package com.signbridge.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.signbridge.data.local.entities.TranslationEntity
import com.signbridge.domain.repository.TranslationRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TranslationViewModel(
    private val repository: TranslationRepository
) : ViewModel() {

    val allTranslations: StateFlow<List<TranslationEntity>> = repository.getAllTranslations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favorites: StateFlow<List<TranslationEntity>> = repository.getFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun saveTranslation(text: String, mode: String) {
        viewModelScope.launch {
            repository.insertTranslation(
                TranslationEntity(text = text, mode = mode)
            )
        }
    }

    fun deleteTranslation(translation: TranslationEntity) {
        viewModelScope.launch {
            repository.deleteTranslation(translation)
        }
    }
}
