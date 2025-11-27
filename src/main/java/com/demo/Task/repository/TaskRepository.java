package com.demo.Task.repository;

import com.demo.Task.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,  Long> {
}
