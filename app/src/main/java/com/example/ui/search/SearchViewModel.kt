package com.example.ui.search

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

class SearchViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NameRepository

    val searchQuery = MutableStateFlow("")
    val selectedGender = MutableStateFlow("All")
    val selectedAlphabet = MutableStateFlow("All")

    val searchResults: StateFlow<List<IgboName>>

    init {
        val nameDao = AppDatabase.getDatabase(application).nameDao()
        repository = NameRepository(nameDao)

        val allNames = repository.allNames

        searchResults = combine(
            allNames,
            searchQuery,
            selectedGender,
            selectedAlphabet
        ) { names, query, gender, letter ->
            names.filter { item ->
                val matchesQuery = query.isBlank() ||
                        item.name.contains(query, ignoreCase = true) ||
                        item.literalMeaning.contains(query, ignoreCase = true) ||
                        item.culturalStory.contains(query, ignoreCase = true)

                val matchesGender = gender == "All" || item.gender.equals(gender, ignoreCase = true)

                val matchesLetter = letter == "All" || item.name.startsWith(letter, ignoreCase = true)

                matchesQuery && matchesGender && matchesLetter
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun onQueryChange(newQuery: String) {
        searchQuery.value = newQuery
    }

    fun onGenderSelect(gender: String) {
        selectedGender.value = gender
    }

    fun onAlphabetSelect(letter: String) {
        selectedAlphabet.value = letter
    }

    fun toggleFavorite(id: String, currentStatus: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(id, currentStatus)
        }
    }
}
