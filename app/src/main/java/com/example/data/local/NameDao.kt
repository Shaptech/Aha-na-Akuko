package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.IgboName
import kotlinx.coroutines.flow.Flow

@Dao
interface NameDao {
    @Query("SELECT * FROM igbo_names ORDER BY name ASC")
    fun getAllNames(): Flow<List<IgboName>>

    @Query("SELECT * FROM igbo_names WHERE isFavorite = 1 ORDER BY name ASC")
    fun getFavoriteNames(): Flow<List<IgboName>>

    @Query("SELECT * FROM igbo_names WHERE isNameOfDay = 1 LIMIT 1")
    fun getNameOfDay(): Flow<IgboName?>

    @Query("""
        SELECT * FROM igbo_names 
        WHERE name LIKE '%' || :query || '%' 
           OR literalMeaning LIKE '%' || :query || '%' 
           OR culturalStory LIKE '%' || :query || '%'
        ORDER BY name ASC
    """)
    fun searchNames(query: String): Flow<List<IgboName>>

    @Query("SELECT COUNT(*) FROM igbo_names")
    suspend fun getNamesCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNames(names: List<IgboName>)

    @Query("UPDATE igbo_names SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: String, isFavorite: Boolean)
}
