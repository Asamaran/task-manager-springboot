package com.example.task_manager.service;

import com.example.task_manager.model.Task;
import com.example.task_manager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class TaskService {
    private final TaskRepository taskRepository;
    public TaskService(TaskRepository taskRepository){
        this.taskRepository=taskRepository;
    }

    public List<Task> getAllTasks(){return taskRepository.findAll();}

    public Optional<Task> getTaskById(Long id){ return taskRepository.findById(id);}

    public Task createTask(Task task){
        return taskRepository.save(task);
    }
    public Task updateTask(Task task){
        return taskRepository.save(task);
    }
    public boolean deleteTask(Long id){
        return taskRepository.findById(id)
                .map(task -> {
                    taskRepository.delete(task);
                    return true;
                }).orElse(false);
    }
}
