package com.demo.Task.service;

import com.demo.Task.model.Task;

import java.util.List;

public interface TaskService {
    Task create(Task task);
    List<Task> getAll();
    Task getById(Long id);
    Task update(Long id, Task task);
    void delete(Long id);
    Task markAsCompleted(Long id);
}
