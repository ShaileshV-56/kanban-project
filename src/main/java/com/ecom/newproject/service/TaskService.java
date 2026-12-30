package com.ecom.newproject.service;


import com.ecom.newproject.entity.Task;
import com.ecom.newproject.entity.TaskStatus;
import com.ecom.newproject.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }


    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task create(String title, TaskStatus status){
        Task task = taskRepository.save(title, status == null ? TaskStatus.TODO : status);
        return task;
    }

    public Task updateStatus(Long id, TaskStatus status){
        Task task = taskRepository.findById(id).orElse(null);
        return task;
    }
}
