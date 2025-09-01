package com.bbva.clase06.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    
    private String id;
    private String title;
    private boolean completed;
    
    public TaskResponse(com.bbva.clase06.domain.Task task) {
        this.id = task.getId();
        this.title = task.getTitle();
        this.completed = task.isCompleted();
    }
}
