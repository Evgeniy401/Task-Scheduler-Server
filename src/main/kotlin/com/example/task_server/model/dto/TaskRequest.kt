package com.example.task_server.model.dto

import java.time.LocalDateTime

data class TaskRequest(
    val title: String,
    val body: String,
    val priority: String = "NONE",
    val isCompleted: Boolean = false
)

data class TaskResponse(
    val id: Int,
    val title: String,
    val body: String,
    val priority: String,
    val isCompleted: Boolean,
    val createdAt: String,
    val updatedAt: String
)

data class ErrorResponse(
    val message: String,
    val timestamp: LocalDateTime = LocalDateTime.now()
)
