package com.example.task_server.controller

import com.example.task_server.model.dto.ErrorResponse
import com.example.task_server.model.dto.TaskRequest
import com.example.task_server.service.TaskNotFoundException
import com.example.task_server.service.TaskService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tasks")
@Tag(name = "Tasks", description = "Task management API")
class TaskController(
    private val taskService: TaskService
) {

    @GetMapping
    @Operation(summary = "Get all tasks")
    fun getAllTasks(): ResponseEntity<List<TaskResponse>> {
        val tasks = taskService.getAllTasks()
        return ResponseEntity.ok(tasks)
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get task by ID")
    fun getTaskById(@PathVariable id: Int): ResponseEntity<TaskResponse> {
        val task = taskService.getTaskById(id)
        return ResponseEntity.ok(task)
    }

    @PostMapping
    @Operation(summary = "Create a new task")
    fun createTask(@RequestBody request: TaskRequest): ResponseEntity<TaskResponse> {
        val task = taskService.createTask(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(task)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update task by ID")
    fun updateTask(
        @PathVariable id: Int,
        @RequestBody request: TaskRequest
    ): ResponseEntity<TaskResponse> {
        val task = taskService.updateTask(id, request)
        return ResponseEntity.ok(task)
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete task by ID")
    fun deleteTask(@PathVariable id: Int): ResponseEntity<Void> {
        taskService.deleteTask(id)
        return ResponseEntity.noContent().build()
    }

    @PutMapping("/{id}/complete")
    @Operation(summary = "Mark task as completed")
    fun completeTask(@PathVariable id: Int): ResponseEntity<TaskResponse> {
        val task = taskService.completeTask(id)
        return ResponseEntity.ok(task)
    }

    @ExceptionHandler(TaskNotFoundException::class)
    fun handleTaskNotFoundException(ex: TaskNotFoundException): ResponseEntity<ErrorResponse> {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse(ex.message ?: "Task not found"))
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(ex: Exception): ResponseEntity<ErrorResponse> {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(ErrorResponse("Internal server error: ${ex.message}"))
    }
}

typealias TaskResponse = com.example.task_server.model.dto.TaskResponse