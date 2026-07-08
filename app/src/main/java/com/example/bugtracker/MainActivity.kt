package com.example.bugtracker
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.bugtracker.database.AppDatabase
import com.example.bugtracker.repository.IssueRepository
import com.example.bugtracker.ui.screen.IssueScreen
import com.example.bugtracker.ui.theme.BugTrackerTheme
import com.example.bugtracker.viewmodel.IssueViewModel
import com.example.bugtracker.worker.SyncWorker
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "bug_tracker_db"
        ).build()

        val repository = IssueRepository(database.issueDao())

        val viewModel = IssueViewModel(repository)

        // Schedule automatic synchronization every 15 minutes
        val syncRequest =
            PeriodicWorkRequestBuilder<SyncWorker>(
                15,
                TimeUnit.MINUTES
            ).build()

        WorkManager.getInstance(applicationContext)
            .enqueueUniquePeriodicWork(
                "IssueSync",
                ExistingPeriodicWorkPolicy.KEEP,
                syncRequest
            )

        setContent {
            BugTrackerTheme {
                IssueScreen(viewModel)
            }
        }
    }
}