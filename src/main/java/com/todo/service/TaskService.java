package com.todo.service;

import com.todo.model.Task;
import com.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task addTask(Task task) {

        return repository.save(task);
    }
    public List<Task> getAllTasks(){
        return repository.findAll();
    }
    public void deleteTask(Long id){
        repository.deleteById(id);

    }
    public Task updateTask(Long id , Task updatedTask)
    {
        Task existingTask = repository.findById(id).orElseThrow(()-> new RuntimeException("Task not found"));
        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setCompleted(updatedTask.isCompleted());
        return repository.save(existingTask);

    }


}
