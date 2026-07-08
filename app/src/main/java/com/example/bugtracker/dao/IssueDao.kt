package com.example.bugtracker.dao

import androidx.room.*
import com.example.bugtracker.data.Issue
import kotlinx.coroutines.flow.Flow

@Dao
interface IssueDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIssue(issue: Issue)

    @Query("SELECT * FROM issues")
    fun getAllIssues(): Flow<List<Issue>>

    @Update
    suspend fun updateIssue(issue: Issue)

    @Delete
    suspend fun deleteIssue(issue: Issue)
}