package com.todo.controller;

import com.todo.model.Task;
import com.todo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

private final TaskService service;

    public TaskController (TaskService service){
        this.service = service;
    }
    @PostMapping
    public Task addTask(@Valid @RequestBody Task task){
        return service.addTask(task);
    }
    @GetMapping
    public List<Task> getTasks(){
        return service.getAllTasks();
    }
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        service.deleteTask(id);
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id ,@Valid @RequestBody Task task){
        return service.updateTask(id,task);
    }
}
