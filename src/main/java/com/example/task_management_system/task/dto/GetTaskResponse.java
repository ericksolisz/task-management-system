package com.example.task_management_system.task.dto;

public record GetTaskResponse(
        String id,
        String title,
        String description,
        String status,
        String author,
        String assignee
) {
}
