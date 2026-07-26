package com.example.ui.favorites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.IgboName
import com.example.data.repository.NameRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NameRepository

    val favoriteFilterQuery = MutableStateFlow("")
    val favoriteNames: StateFlow<List<IgboName>>

    init {
        val nameDao = AppDatabase.getDatabase(application).nameDao()
        repository = NameRepository(nameDao)

        val rawFavorites = repository.favoriteNames

        favoriteNames = combine(rawFavorites, favoriteFilterQuery) { list, query ->
            if (query.isBlank()) list
            else list.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.literalMeaning.contains(query, ignoreCase = true)
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun onQueryChange(query: String) {
        favoriteFilterQuery.value = query
    }

    fun toggleFavorite(id: String, currentStatus: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(id, currentStatus)
        }
    }
}
