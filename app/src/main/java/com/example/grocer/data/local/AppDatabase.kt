package com.example.grocer.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Category::class, Item::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
    abstract fun itemDao(): ItemDao
}