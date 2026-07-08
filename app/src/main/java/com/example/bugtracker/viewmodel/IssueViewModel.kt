package com.example.bugtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bugtracker.data.Issue
import com.example.bugtracker.repository.IssueRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IssueViewModel(
    private val repository: IssueRepository
) : ViewModel() {

    // Live list of issues from Room
    val issues: StateFlow<List<Issue>> =
        repository.allIssues.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun insert(issue: Issue) {
        viewModelScope.launch {
            repository.insert(issue)
        }
    }

    fun update(issue: Issue) {
        viewModelScope.launch {
            repository.update(issue)
        }
    }

    fun delete(issue: Issue) {
        viewModelScope.launch {
            repository.delete(issue)
        }
    }
}