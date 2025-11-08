package com.example.task_4.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task_4.network.Episode
import com.example.task_4.network.EpisodesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface EpisodesUiState {
    object Loading : EpisodesUiState
    data class Success(val items: List<Episode>) : EpisodesUiState
    data class Error(val message: String) : EpisodesUiState
}

class EpisodesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<EpisodesUiState>(EpisodesUiState.Loading)
    val uiState: StateFlow<EpisodesUiState> = _uiState

    init {
        loadEpisodes()
    }

    fun loadEpisodes(page: Int = 1) {
        _uiState.value = EpisodesUiState.Loading
        viewModelScope.launch {
            try {
                val resp = EpisodesRepository.fetchEpisodes(page)
                _uiState.value = EpisodesUiState.Success(resp.results)
            } catch (e: Exception) {
                _uiState.value = EpisodesUiState.Error(e.localizedMessage ?: "Ошибка загрузки")
            }
        }
    }
}
