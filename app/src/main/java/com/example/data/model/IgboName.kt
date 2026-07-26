package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "igbo_names")
data class IgboName(
    @PrimaryKey
    val id: String,
    val name: String,
    val pronunciation: String,
    val literalMeaning: String,
    val culturalStory: String,
    val gender: String, // "Male", "Female", "Unisex"
    val category: String, // "Spiritual", "Gratitude", "Royalty", "Joy", "Guidance"
    val isNameOfDay: Boolean = false,
    val isFavorite: Boolean = false,
    val region: String = "Igboland",
    val proverbOrContext: String = "",
    val bibleVerse: String = "",
    val language: String = "Igbo",
    val relatedNames: String = ""
)
