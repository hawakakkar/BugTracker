package com.example.bugtracker.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.bugtracker.network.RetrofitClient

class SyncWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {

        return try {

            // Retrieve issues from remote server
            RetrofitClient.apiService.getIssues()

            // If synchronization succeeds
            Result.success()

        } catch (e: Exception) {

            // Retry automatically if synchronization fails
            Result.retry()

        }

    }
}