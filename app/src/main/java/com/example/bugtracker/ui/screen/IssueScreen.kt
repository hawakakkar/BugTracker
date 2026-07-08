package com.example.bugtracker.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bugtracker.data.Issue
import com.example.bugtracker.viewmodel.IssueViewModel

@Composable
fun IssueScreen(viewModel: IssueViewModel) {

    val issues by viewModel.issues.collectAsState()

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("High") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = priority,
            onValueChange = { priority = it },
            label = { Text("Priority") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                if (title.isNotBlank() && description.isNotBlank()) {

                    viewModel.insert(
                        Issue(
                            title = title,
                            description = description,
                            priority = priority,
                            status = "Open",
                            creationDate = "2026-07-07"
                        )
                    )

                    title = ""
                    description = ""
                    priority = "High"
                }
            }
        ) {

            Text("Add Issue")

        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(issues) { issue ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(text = "Title: ${issue.title}")

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(text = "Description: ${issue.description}")

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(text = "Priority: ${issue.priority}")

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(text = "Status: ${issue.status}")

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(text = "Created: ${issue.creationDate}")

                    }
                }
            }
        }
    }
}