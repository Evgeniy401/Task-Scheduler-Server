package com.example.task_server.service

import com.example.task_server.model.TaskEntity
import com.example.task_server.model.TaskPriority
import com.example.task_server.model.dto.TaskRequest
import com.example.task_server.model.dto.TaskResponse
import com.example.task_server.repository.TaskRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class TaskService(
    private val taskRepository: TaskRepository
) {

    fun getAllTasks(): List<TaskResponse> {
        return taskRepository.findAllByOrderByUpdatedAtDesc()
            .map { it.toResponse() }
    }

    fun getTaskById(id: Int): TaskResponse {
        val task = taskRepository.findById(id)
            .orElseThrow { TaskNotFoundException("Task with id $id not found") }
        return task.toResponse()
    }

    @Transactional
    fun createTask(request: TaskRequest): TaskResponse {
        val task = TaskEntity(
            title = request.title,
            body = request.body,
            priority = TaskPriority.valueOf(request.priority.uppercase()),
            isCompleted = request.isCompleted
        )

        val savedTask = taskRepository.save(task)
        return savedTask.toResponse()
    }

    @Transactional
    fun updateTask(id: Int, request: TaskRequest): TaskResponse {
        val task = taskRepository.findById(id)
            .orElseThrow { TaskNotFoundException("Task with id $id not found") }

        task.title = request.title
        task.body = request.body
        task.priority = TaskPriority.valueOf(request.priority.uppercase())
        task.isCompleted = request.isCompleted

        val updatedTask = taskRepository.save(task)
        return updatedTask.toResponse()
    }

    @Transactional
    fun deleteTask(id: Int) {
        if (!taskRepository.existsById(id)) {
            throw TaskNotFoundException("Task with id $id not found")
        }
        taskRepository.deleteById(id)
    }

    @Transactional
    fun completeTask(id: Int): TaskResponse {
        val task = taskRepository.findById(id)
            .orElseThrow { TaskNotFoundException("Task with id $id not found") }

        task.isCompleted = true
        val updatedTask = taskRepository.save(task)
        return updatedTask.toResponse()
    }

    private fun TaskEntity.toResponse(): TaskResponse {
        return TaskResponse(
            id = this.id,
            title = this.title,
            body = this.body,
            priority = this.priority.name,
            isCompleted = this.isCompleted,
            createdAt = this.createdAt.toString(),
            updatedAt = this.updatedAt.toString()
        )
    }
}

class TaskNotFoundException(message: String) : RuntimeException(message)