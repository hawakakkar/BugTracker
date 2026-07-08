package com.example.bugtracker.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.bugtracker.dao.IssueDao
import com.example.bugtracker.data.Issue

@Database(
    entities = [Issue::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun issueDao(): IssueDao

}