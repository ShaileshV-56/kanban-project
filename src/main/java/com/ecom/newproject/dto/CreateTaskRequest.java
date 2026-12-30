package com.ecom.newproject.dto;


import com.ecom.newproject.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskRequest(@NotBlank @Size(max=255) String title, TaskStatus status) {
}
