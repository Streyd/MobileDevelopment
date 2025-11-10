package com.example.task_4.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.task_4.data.AppDatabase
import com.example.task_4.repository.EpisodesRepository
import com.example.task_4.network.Episode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EpisodesViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val repo = EpisodesRepository(db.episodeDao())

    val episodesStateFlow: StateFlow<List<Episode>> =
        repo.observeLocal()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        viewModelScope.launch {
            if (repo.isLocalEmpty()) {
                refresh()
            }
        }
    }

    fun refresh(page: Int = 1) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repo.refreshFromNetwork(page)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
}
