package com.example.grocer.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Insert
    suspend fun insert(item: Item)

    @Delete
    suspend fun delete(item: Item)

    @Query("SELECT * FROM items WHERE categoryId = :categoryId ORDER BY name ASC")
    fun getItemsForCategory(categoryId: Int): Flow<List<Item>>
}