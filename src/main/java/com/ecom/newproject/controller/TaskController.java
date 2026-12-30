package com.ecom.newproject.controller;

import com.ecom.newproject.dto.CreateTaskRequest;
import com.ecom.newproject.dto.UpdateStatusRequest;
import com.ecom.newproject.entity.Task;
import com.ecom.newproject.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> findAll() {
        return taskService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@Valid @RequestBody CreateTaskRequest request) {
        return taskService.create(request.title(), request.status());
    }

    @PatchMapping("/{id}/status")
    public Task updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest request){
        return taskService.updateStatus(id, request.status());
    }
}
