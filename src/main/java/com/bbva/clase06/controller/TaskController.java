package com.bbva.clase06.controller;

import com.bbva.clase06.domain.Task;
import com.bbva.clase06.service.TaskService;
import com.bbva.clase06.web.TaskRequest;
import com.bbva.clase06.web.TaskResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
public class TaskController {
    
    private final TaskService taskService;
    
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    
    @GetMapping("/hello")
    public String hello() {
        return "HELLO";
    }
    
    @PostMapping("/tasks/mongo")
    public ResponseEntity<TaskResponse> createTaskInMongo(@Valid @RequestBody TaskRequest request) {
        Task task = new Task(request.getTitle(), request.isCompleted());
        Task savedTask = taskService.saveToMongo(task);
        TaskResponse response = new TaskResponse(savedTask);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PostMapping("/tasks/firebase")
    public ResponseEntity<TaskResponse> createTaskInFirebase(@Valid @RequestBody TaskRequest request) {
        Task task = new Task(request.getTitle(), request.isCompleted());
        String id = taskService.saveToFirestore(task);
        Task savedTask = taskService.findByIdFromFirestore(id);
        TaskResponse response = new TaskResponse(savedTask);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/tasks/mongo/{id}")
    public ResponseEntity<TaskResponse> getTaskFromMongo(@PathVariable String id) {
        Task task = taskService.findByIdFromMongo(id);
        if (task != null) {
            TaskResponse response = new TaskResponse(task);
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/tasks/firebase/{id}")
    public ResponseEntity<TaskResponse> getTaskFromFirebase(@PathVariable String id) {
        Task task = taskService.findByIdFromFirestore(id);
        if (task != null) {
            TaskResponse response = new TaskResponse(task);
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
