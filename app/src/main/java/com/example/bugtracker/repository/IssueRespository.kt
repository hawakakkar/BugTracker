package com.example.bugtracker.repository

import com.example.bugtracker.dao.IssueDao
import com.example.bugtracker.data.Issue
import com.example.bugtracker.network.RetrofitClient
import kotlinx.coroutines.flow.Flow

class IssueRepository(
    private val dao: IssueDao
) {

    val allIssues: Flow<List<Issue>> = dao.getAllIssues()

    suspend fun insert(issue: Issue) {

        // 1. Save locally (offline first)
        dao.insertIssue(issue)

        // 2. Try sync with server (online)
        try {
            RetrofitClient.apiService.createIssue(issue)
        } catch (e: Exception) {

        }
    }

    suspend fun update(issue: Issue) {
        dao.updateIssue(issue)

        try {
            RetrofitClient.apiService.updateIssue(issue.id, issue)
        } catch (e: Exception) {}
    }

    suspend fun delete(issue: Issue) {
        dao.deleteIssue(issue)

        try {
            RetrofitClient.apiService.deleteIssue(issue.id)
        } catch (e: Exception) {}
    }

}