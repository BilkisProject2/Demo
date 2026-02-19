package com.example.demo.AppDatabase

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.demo.Dao.TaskDao
import com.example.demo.Data.Task

@Database(entities = [Task::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}