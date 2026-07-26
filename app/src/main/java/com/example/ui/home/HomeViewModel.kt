package com.example.ui.home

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

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NameRepository

    val nameOfDay: StateFlow<IgboName?>
    val selectedCategory = MutableStateFlow("All")
    val allNames: StateFlow<List<IgboName>>
    val filteredFeaturedNames: StateFlow<List<IgboName>>

    init {
        val nameDao = AppDatabase.getDatabase(application).nameDao()
        repository = NameRepository(nameDao)

        viewModelScope.launch {
            repository.populateInitialDataIfEmpty()
        }

        nameOfDay = repository.nameOfDay.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

        allNames = repository.allNames.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        filteredFeaturedNames = combine(allNames, selectedCategory) { names, category ->
            if (category == "All") {
                names
            } else {
                names.filter { it.category.equals(category, ignoreCase = true) }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun onCategorySelect(category: String) {
        selectedCategory.value = category
    }

    fun toggleFavorite(id: String, currentStatus: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(id, currentStatus)
        }
    }
}
