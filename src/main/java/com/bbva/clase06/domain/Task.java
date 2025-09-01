package com.bbva.clase06.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    
    private String id;
    private String title;
    private boolean completed;
    
    public Task(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }
}
