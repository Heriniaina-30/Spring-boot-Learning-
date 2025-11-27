package com.demo.Task.service;

import com.demo.Task.exception.ResourceNotFoundException;
import com.demo.Task.model.Task;
import com.demo.Task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImp implements TaskService{

    private final TaskRepository taskRepository;


    @Override
    public Task create(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tache non trouve !"));
    }

    @Override
    public Task update(Long id, Task task) {
        Task existing = getById(id);

        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());

        return taskRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        taskRepository.delete(getById(id));
    }

    @Override
    public Task markAsCompleted(Long id) {
        Task task = getById(id);

        task.setCompleted(true);
        return taskRepository.save(task);
    }
}
