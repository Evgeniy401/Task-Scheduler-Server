package com.example.task_server.repository

import com.example.task_server.model.TaskEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TaskRepository : JpaRepository<TaskEntity, Int> {
    fun findAllByOrderByUpdatedAtDesc(): List<TaskEntity>
    fun findByTitleContainingIgnoreCase(title: String): List<TaskEntity>
}